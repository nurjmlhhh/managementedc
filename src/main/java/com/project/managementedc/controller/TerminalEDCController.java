package com.project.managementedc.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.managementedc.entity.EchoLog;
import com.project.managementedc.entity.TerminalEDC;
import com.project.managementedc.service.EchoLogService;
import com.project.managementedc.service.TerminalEDCService;

@RestController
@RequestMapping("/api")
public class TerminalEDCController {
    @Autowired
    TerminalEDCService terminalEDCService;

    @Autowired
    EchoLogService echoLogService;

    @PostMapping("/terminal/create")
    public ResponseEntity<TerminalEDC> create(@RequestBody TerminalEDC terminal) {
        return ResponseEntity.ok(terminalEDCService.save(terminal));
    }

    @GetMapping("/terminal/findbyid/{id}")
    public ResponseEntity<TerminalEDC> findById(@PathVariable Long id) {
        return ResponseEntity.ok(terminalEDCService.findById(id));
    }

    @PutMapping("/terminal/update/{id}")
    public ResponseEntity<TerminalEDC> update(@PathVariable Long id, @RequestBody TerminalEDC terminal) {
        return ResponseEntity.ok(terminalEDCService.update(id, terminal));
    }

    @DeleteMapping("/terminal/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        terminalEDCService.delete(id);
        return ResponseEntity.ok("Terminal deleted");
    }

    @PostMapping("/edc/echo")
    public ResponseEntity<String> echo(@RequestHeader(value = "Signature", required = false) String signature,           
            @RequestBody Map<String, String> body) {
        try {
            String terminalId = body != null ? body.get("terminalId") : null;
            String dateTime = LocalDateTime.now().toString();
            echoLogService.validateAndSaveEchoLog(terminalId, dateTime, signature);
            return ResponseEntity.ok("Echo received for terminal " + terminalId);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @GetMapping("/edc/echo-logs")
    public ResponseEntity <List<EchoLog>> getallLogs(){
        return ResponseEntity.ok(echoLogService.getAllLogs());
    }

    @GetMapping("/edc/echo-logs/{id}")
    public ResponseEntity<EchoLog> getLogsByTerminal(@PathVariable Long id){
        return ResponseEntity.ok(echoLogService.getLogsForTerminal(id));
    }
}
