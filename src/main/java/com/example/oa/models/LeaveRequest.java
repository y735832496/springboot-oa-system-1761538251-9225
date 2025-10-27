import javax.persistence.*;
import java.time.LocalDate;

/**
 * 请假申请实体类，用于表示请假数据模型。
 * 
 * @author Your Name
 */
@Entity
@Table(name = "leave_requests")
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String employeeName;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeaveType leaveType;

    @Column(nullable = false)
    private LeaveStatus status;

    public LeaveRequest() {
        // 默认构造函数
    }

    public LeaveRequest(String employeeName, LocalDate startDate, LocalDate endDate, String reason, LeaveType leaveType, LeaveStatus status) {
        this.employeeName = employeeName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.leaveType = leaveType;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LeaveType getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(LeaveType leaveType) {
        this.leaveType = leaveType;
    }

    public LeaveStatus getStatus() {
        return status;
    }

    public void setStatus(LeaveStatus status) {
        this.status = status;
    }

    /**
     * 请假类型枚举。
     */
    public enum LeaveType {
        ANNUAL,
        SICK,
        UNPAID,
        MATERNITY,
        PATERNITY
    }

    /**
     * 请假状态枚举。
     */
    public enum LeaveStatus {
        PENDING,
        APPROVED,
        REJECTED
    }
}
```

这个类 `LeaveRequest` 是一个 JPA 实体，用来表示请假申请的数据模型。它包含了请假申请的基本信息，如员工名称、开始和结束日期、请假原因、请假类型和状态。枚举 `LeaveType` 和 `LeaveStatus` 分别用来表示请假类型和请假申请的状态。此类应与 Spring Data JPA 的 repository 接口配合使用，以便在 MySQL 数据库中持久化数据。