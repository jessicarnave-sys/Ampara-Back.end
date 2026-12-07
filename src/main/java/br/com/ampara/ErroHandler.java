package br.com.ampara;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ErroHandler {

    // 400: campos inválidos (@NotBlank, @Email, @Future etc.)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validacao(MethodArgumentNotValidException ex) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> campos.put(e.getField(), e.getDefaultMessage()));

        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("status", 400);
        corpo.put("mensagem", "Dados inválidos");
        corpo.put("erros", campos);
        return ResponseEntity.badRequest().body(corpo);
    }

    // 404 e 409 lançados pelos services (ResponseStatusException)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> status(ResponseStatusException ex) {
        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("status", ex.getStatusCode().value());
        corpo.put("mensagem", ex.getReason());
        return ResponseEntity.status(ex.getStatusCode()).body(corpo);
    }

    // 400: JSON malformado ou data em formato errado
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> jsonInvalido(HttpMessageNotReadableException ex) {
        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("status", 400);
        corpo.put("mensagem", "Corpo da requisição inválido. Confira o JSON e o formato da data (ex.: 2027-01-15T09:00:00)");
        return ResponseEntity.badRequest().body(corpo);
    }

    // 409: excluir algo que tem contratação ligada (chave estrangeira)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> integridade(DataIntegrityViolationException ex) {
        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("status", 409);
        corpo.put("mensagem", "Operação não permitida: o registro está vinculado a outros dados");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(corpo);
    }
}