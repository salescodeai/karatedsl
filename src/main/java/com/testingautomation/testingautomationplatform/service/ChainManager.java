package com.testingautomation.testingautomationplatform.service;

import com.testingautomation.testingautomationplatform.dto.ChainRequestDto;
import com.testingautomation.testingautomationplatform.dto.ChainResponseDto;
import com.testingautomation.testingautomationplatform.dto.ChainStepDto;
import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.model.Chain;
import com.testingautomation.testingautomationplatform.model.ChainStep;
import com.testingautomation.testingautomationplatform.model.TestCase;
import com.testingautomation.testingautomationplatform.repository.ChainRepository;
import com.testingautomation.testingautomationplatform.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ChainManager {

    private final ChainRepository chainRepository;
    private final TestCaseRepository testCaseRepository;
    private final DtoMapper dtoMapper;

    @Transactional
    public ChainResponseDto createChain(ChainRequestDto requestDto) {
        Chain chain = dtoMapper.toChain(requestDto);
        List<ChainStep> steps = processChainSteps(requestDto.steps(), chain);
        chain.getSteps().addAll(steps);
        Chain savedChain = chainRepository.save(chain);
        return dtoMapper.toChainResponseDto(savedChain);
    }

    @Transactional(readOnly = true)
    public List<ChainResponseDto> getAllChains() {
        return chainRepository.findAll().stream()
                .map(dtoMapper::toChainResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ChainResponseDto getChainById(UUID id) {
        Chain chain = chainRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chain not found with id: " + id));
        return dtoMapper.toChainResponseDto(chain);
    }

    @Transactional
    public ChainResponseDto updateChain(UUID id, ChainRequestDto requestDto) {
        Chain chain = chainRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chain not found with id: " + id));

        chain.setName(requestDto.name());
        chain.setDescription(requestDto.description());

        // Clear old steps and add new ones
        chain.getSteps().clear();
        List<ChainStep> steps = processChainSteps(requestDto.steps(), chain);
        chain.getSteps().addAll(steps);

        Chain updatedChain = chainRepository.save(chain);
        return dtoMapper.toChainResponseDto(updatedChain);
    }

    @Transactional
    public void deleteChain(UUID id) {
        if (!chainRepository.existsById(id)) {
            throw new ResourceNotFoundException("Chain not found with id: " + id);
        }
        chainRepository.deleteById(id);
    }

    private List<ChainStep> processChainSteps(List<ChainStepDto> stepDtos, Chain chain) {
        if (stepDtos == null) {
            return List.of();
        }
        return stepDtos.stream().map(stepDto -> {
            TestCase testCase = testCaseRepository.findById(stepDto.testCaseId())
                    .orElseThrow(() -> new ResourceNotFoundException("TestCase not found with id: " + stepDto.testCaseId()));
            return dtoMapper.toChainStep(stepDto, chain, testCase);
        }).collect(Collectors.toList());
    }
}
