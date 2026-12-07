package fptu.exe202.signify.apiresponse.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import org.slf4j.MDC;

import java.time.OffsetDateTime;
import java.util.Map;

/**
 * Unified API response wrapper for all REST endpoints.
 *
 * @param <T> the type of the response data
 */
@JsonPropertyOrder({"success", "status", "code", "message", "data", "errors", "timestamp", "path", "traceId"})
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ApiResponse<T> {

    private final boolean success;
    private final int status;
    private final String code;
    private final String message;
    private final T data;
    private final Map<String, String> errors;
    private final OffsetDateTime timestamp;
    private final String path;
    private final String traceId;

    private ApiResponse(boolean success, int status, String code, String message,
                        T data, Map<String, String> errors, String path) {
        this.success = success;
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
        this.errors = errors;
        this.timestamp = OffsetDateTime.now();
        this.path = path;
        this.traceId = MDC.get("traceId");
    }

    // ──────────────────────────── Success factories ────────────────────────────

    /**
     * Creates a success response with data and default message.
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, 200, null, "Success", data, null, null);
    }

    /**
     * Creates a success response with a custom message and data.
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, 200, null, message, data, null, null);
    }

    /** Creates a 201 Created response. */
    public static <T> ApiResponse<T> created(T data) {
        return new ApiResponse<>(true, 201, null, "Created", data, null, null);
    }

    /** Creates a 201 Created response with a custom message. */
    public static <T> ApiResponse<T> created(String message, T data) {
        return new ApiResponse<>(true, 201, null, message, data, null, null);
    }

    // ──────────────────────────── Error factories ─────────────────────────────

    /**
     * Creates an error response without field-level errors.
     */
    public static ApiResponse<Void> error(int status, String message) {
        return new ApiResponse<>(false, status, null, message, null, null, null);
    }

    /**
     * Creates an error response with field-level validation errors.
     */
    public static ApiResponse<Void> error(int status, String message,
                                          Map<String, String> errors) {
        return new ApiResponse<>(false, status, null, message, null, errors, null);
    }

    // ──────────────────── Internal builder for handler use ────────────────────

    /**
     * Creates an error response with path information (used by GlobalExceptionHandler).
     */
    public static ApiResponse<Void> error(int status, String message, String path) {
        return new ApiResponse<>(false, status, null, message, null, null, path);
    }

    /**
     * Creates an error response with path and field-level errors (used by GlobalExceptionHandler).
     */
    public static ApiResponse<Void> error(int status, String message,
                                          Map<String, String> errors, String path) {
        return new ApiResponse<>(false, status, null, message, null, errors, path);
    }

    /** Creates an error response with a business code and request path. */
    public static ApiResponse<Void> error(int status, String code, String message, String path) {
        return new ApiResponse<>(false, status, code, message, null, null, path);
    }

    // ──────────────────────────── Getters ─────────────────────────────────────

    public boolean isSuccess() {
        return success;
    }

    public int getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public String getTraceId() {
        return traceId;
    }
}
