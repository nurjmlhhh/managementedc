package com.project.managementedc.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.managementedc.entity.EchoLog;
import com.project.managementedc.repository.EchoLogRepository;
import com.project.managementedc.util.SignatureValidator;

@Service
public class EchoLogService {
    @Autowired
    EchoLogRepository echoLogRepository;

    @Autowired
    TerminalEDCService terminalEDCService;

    public void validateAndSaveEchoLog(String terminalId, String dateTime, String signature){
        if(terminalId == null || dateTime == null || signature == null){
            throw new RuntimeException("Invalid echo log data");
        }

        if(!terminalEDCService.existsByTerminalId(terminalId)){
            throw new RuntimeException("Terminal not found");
        }

        boolean ok = SignatureValidator.isValid(signature, terminalId, dateTime);
        if(!ok){
            throw new RuntimeException("Invalid signature");
        }

        EchoLog log = new EchoLog();
        log.setTerminalId(terminalId);
        log.setTimestamp(LocalDateTime.now());
        echoLogRepository.save(log);

        
    }
    public List<EchoLog> getAllLogs(){
        return echoLogRepository.findAll();
    }
    public EchoLog getLogsForTerminal(Long id){
            return echoLogRepository.findById(id).orElse(null);
        }
}
