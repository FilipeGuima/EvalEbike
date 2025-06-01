package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TestError {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long errorId;

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private String exceptionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "test_id")
    private Test test;


    public TestError() {}

    public TestError(Long errorId, String message, LocalDateTime date, String exceptionType, Test test) {
        this.errorId = errorId;
        this.message = message;
        this.date = date;
        this.exceptionType = exceptionType;
        this.test = test;
    }

    public String getExceptionType() {
        return exceptionType;
    }

    public void setExceptionType(String exceptionType) {
        this.exceptionType = exceptionType;
    }

    public Long getErrorId() {
        return errorId;
    }

    public void setErrorId(Long errorId) {
        this.errorId = errorId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Test getTest() {
        return test;
    }

    public void setTest(Test test) {
        this.test = test;
    }
}
