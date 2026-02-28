# Tiêu Chuẩn Code - Backend Spring Boot

Tài liệu này định nghĩa các tiêu chuẩn code cho dự án ToyZa Backend. Tất cả các thành viên trong team phải tuân thủ các quy tắc này để đảm bảo code quality, tính nhất quán và dễ bảo trì.

## 📋 Mục Lục

1. [Cấu Trúc Thư Mục](#cấu-trúc-thư-mục)
2. [Quy Tắc Đặt Tên](#quy-tắc-đặt-tên)
3. [Java Code Style](#java-code-style)
4. [Spring Boot Conventions](#spring-boot-conventions)
5. [Xử Lý Exception](#xử-lý-exception)
6. [DTO & Mapping](#dto--mapping)
7. [Service Layer](#service-layer)
8. [Controller Layer](#controller-layer)
9. [Entity & JPA](#entity--jpa)
10. [Security](#security)
11. [Logging](#logging)
12. [Comments & Documentation](#comments--documentation)
13. [Git Workflow](#git-workflow)

---

## 1. Cấu Trúc Thư Mục

```
src/main/java/com/toyza/
├── ToyZaApplication.java          # Entry point
├── common/                          # Shared utilities
│   └── HttpClientConfig.java
├── config/                          # Configuration classes
│   ├── SecurityConfig.java
│   ├── CloudinaryConfig.java
│   ├── DataInitializer.java
│   └── momo/, paypal/, vnpay/       # Payment gateways
├── controller/                      # API endpoints
│   ├── Auth/Admin/Public*Controller.java
│   └── *Controller.java
├── dto/                             # Data Transfer Objects
│   ├── request/                     # Request DTOs
│   ├── response/                    # Response DTOs
│   └── internal/                    # Internal DTOs (DTO between layers)
├── entity/                          # JPA entities
│   └── *.java
├── enums/                           # Enumerations
│   └── *.java
├── exception/                       # Custom exceptions
│   ├── BaseException.java
│   ├── GlobalExceptionHandler.java
│   └── *Exception.java
├── mapper/                          # MapStruct mappers
│   └── *Mapper.java
├── payment/                         # Payment-related classes
│   └── gateway/
├── repository/                      # JPA repositories
│   └── *Repository.java
├── security/                        # Security components
│   ├── JwtService.java
│   ├── JwtAuthenticationFilter.java
│   └── oauth/
├── service/                         # Business logic
│   ├── interfaces/                  # Service interfaces
│   │   └── *Service.java
│   ├── impl/                        # Service implementations
│   │   └── *ServiceImpl.java
│   └── result/                      # Result/Response classes

src/main/resources/
├── application.yml                  # Main configuration
├── application-dev.yml              # Development profile
├── application-prod.yml             # Production profile
└── static/                          # Static files
```

---

## 2. Quy Tắc Đặt Tên

### Package Names
- **Quy tắc**: Sử dụng lowercase, từng cấp độ ngăn cách bởi dấu chấm
- **Format**: `com.toyza.<feature_group>`
- ✅ **Đúng**: `com.toyza.service`, `com.toyza.controller`, `com.toyza.dto.request`
- ❌ **Sai**: `com.toyza.Service`, `com.toyza.CONTROLLER`, `com.toyza.dtoRequest`

### Class Names
- **Quy tắc**: PascalCase, noun, mô tả rõ ràng
- ✅ **Entity**: `User`, `Product`, `Order`, `Promotion`
- ✅ **Controller**: `UserController`, `ProductController`, `OrderController`
- ✅ **Service**: `UserService`, `ProductService` (interface), `UserServiceImpl` (implementation)
- ✅ **DTO**: `LoginRequest`, `UserResponse`, `ProductDTO`
- ✅ **Exception**: `UserNotFoundException`, `InvalidCredentialException`
- ✅ **Mapper**: `UserMapper`, `ProductMapper` (MapStruct interface)
- ✅ **Repository**: `UserRepository`, `ProductRepository`
- ❌ **Sai**: `user`, `UserSvc`, `UService`, `DtoRequest`

### Variable Names
- **Quy tắc**: camelCase, bắt đầu bằng chữ thường, mô tả ý nghĩa
- ✅ **Đúng**: `userId`, `firstName`, `isActive`, `createdDate`
- ❌ **Sai**: `user_id`, `first_name`, `UserID`, `i`, `temp`, `x`

### Method Names
- **Quy tắc**: camelCase, động từ, mô tả hành động
- ✅ **Đúng**: `getUserById()`, `createUser()`, `updateUser()`, `deleteById()`
- ✅ **Boolean methods**: `isActive()`, `hasPermission()`, `canDelete()`
- ❌ **Sai**: `GetUserById()`, `user_create()`, `getUser_ById()`

### Constants
- **Quy tắc**: SCREAMING_SNAKE_CASE, toàn bộ uppercase
- ✅ **Đúng**: `MAX_RETRY_COUNT`, `DEFAULT_PAGE_SIZE`, `TOKEN_EXPIRATION_TIME`
- ❌ **Sai**: `max_retry_count`, `MaxRetryCount`

### Database Naming
- **Quy tắc**: lowercase, snake_case, số ít
- ✅ **Table**: `users`, `products`, `order_items`
- ✅ **Column**: `user_id`, `first_name`, `created_at`
- ❌ **Sai**: `Users`, `ProductList`, `User_IDs`

---

## 3. Java Code Style

### 3.1 Imports
```java
// ✅ Đúng: Nhóm theo tổ chức, theo cấp độ
import com.toyza.config.SecurityConfig;
import com.toyza.dto.request.LoginRequest;
import com.toyza.entity.User;
import com.toyza.exception.BusinessException;
import com.toyza.service.interfaces.UserService;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
```

- Không import wildcard (`import java.util.*`)
- Sắp xếp: project → Jakarta → Lombok → Spring → Java
- Mỗi nhóm cách nhau một dòng trống

### 3.2 Formatting
```java
// Line length: tối đa 120 ký tự
// ✅ Đúng
public List<UserResponse> getAllActiveUsers(Pageable pageable) {
    return userRepository.findByStatusOrderByCreatedAtDesc(Status.ACTIVE, pageable)
            .map(userMapper::entityToResponse)
            .getContent();
}

// ❌ Sai (quá dài)
public List<UserResponse> getAllActiveUsers(Pageable pageable) { return userRepository.findByStatusOrderByCreatedAtDesc(Status.ACTIVE, pageable).map(userMapper::entityToResponse).getContent(); }
```

### 3.3 Indentation & Spacing
```java
// Indentation: 4 spaces (không dùng tabs)
public class UserService {
    private final UserRepository userRepository;
    
    // Khoảng trống giữa các method
    public User getUserById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}
```

### 3.4 Brace Style
```java
// ✅ Đúng: Opening brace trên cùng dòng (Egyptian style)
public void process() {
    if (condition) {
        // logic
    } else {
        // logic
    }
}

// ❌ Sai
public void process()
{
    if (condition)
    {
        // logic
    }
}
```

---

## 4. Spring Boot Conventions

### 4.1 Annotations
```java
// ✅ Controllers
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}

// ✅ Services
@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    
    @Override
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return userMapper.entityToResponse(user);
    }
}

// ✅ Repositories
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    List<User> findByStatus(Status status);
}

// ✅ Configuration
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.build();
    }
}
```

### 4.2 Dependency Injection
```java
// ✅ Đúng: Constructor injection (field final, không thay đổi)
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    // constructor được generate tự động bởi Lombok
}

// ⚠️ Nếu cần setter injection
@Service
public class UserService {
    private UserRepository userRepository;
    
    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}

// ❌ Sai: Field injection (khó test, không rõ dependencies)
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
}
```

### 4.3 Transactional
```java
// ✅ Đúng: Method level
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    
    @Transactional
    public void updateUser(UUID id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        // auto-commit khi method kết thúc
    }
    
    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        return userRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }
}

// ✅ Class level nếu tất cả methods cần transactional
@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    // ...
}
```

---

## 5. Xử Lý Exception

### 5.1 Exception Hierarchy
```java
// ✅ Base Exception
public abstract class BaseException extends RuntimeException {
    private final ErrorCode errorCode;
    private final HttpStatus httpStatus;
    
    public BaseException(String message, ErrorCode errorCode, HttpStatus httpStatus) {
        super(message);
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }
}

// ✅ Custom Exceptions
public class UserNotFoundException extends BaseException {
    public UserNotFoundException(String message) {
        super(message, ErrorCode.USER_NOT_FOUND, HttpStatus.NOT_FOUND);
    }
}

public class InvalidCredentialException extends BaseException {
    public InvalidCredentialException(String message) {
        super(message, ErrorCode.INVALID_CREDENTIAL, HttpStatus.UNAUTHORIZED);
    }
}

public class InsufficientStockException extends BaseException {
    public InsufficientStockException(String message) {
        super(message, ErrorCode.INSUFFICIENT_STOCK, HttpStatus.BAD_REQUEST);
    }
}
```

### 5.2 Global Exception Handler
```java
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiErrorResponse> handleBaseException(BaseException ex) {
        log.error("Business exception occurred: {}", ex.getMessage());
        
        ApiErrorResponse response = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(ex.getHttpStatus().value())
                .message(ex.getMessage())
                .errorCode(ex.getErrorCode())
                .build();
        
        return new ResponseEntity<>(response, ex.getHttpStatus());
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                ));
        
        ApiErrorResponse response = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Validation failed")
                .validationErrors(errors)
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex) {
        log.error("Unexpected exception occurred", ex);
        
        ApiErrorResponse response = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("An unexpected error occurred")
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
```

### 5.3 Exception Throwing Best Practices
```java
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    
    // ✅ Đúng: Throw ngay khi có lỗi
    public User getUserById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        String.format("User with id %s not found", id)
                ));
    }
    
    // ✅ Đúng: Message rõ ràng, có context
    public void updateUserEmail(UUID id, String newEmail) {
        User user = getUserById(id);
        
        if (userRepository.existsByEmail(newEmail)) {
            throw new ConflictException(
                    String.format("Email %s is already in use", newEmail)
            );
        }
        
        user.setEmail(newEmail);
        userRepository.save(user);
    }
    
    // ❌ Sai: Return null hoặc giá trị mặc định khi có lỗi
    public User getUserByIdBad(UUID id) {
        return userRepository.findById(id).orElse(null);
    }
}
```

---

## 6. DTO & Mapping

### 6.1 DTO Structure
```java
// ✅ Request DTO
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserRequest {
    
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email format is invalid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{8,}$",
            message = "Password must contain uppercase, lowercase, and digits")
    private String password;
}

// ✅ Response DTO (không có sensitive data)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Role role;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Không expose password, refresh token, v.v.
}

// ✅ Internal DTO (giữa các service layers)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthTokenPair {
    private String accessToken;
    private String refreshToken;
}
```

### 6.2 Validation Annotations
```java
// ✅ Đúng: Chi tiết, rõ message
@Getter
@Setter
@NoArgsConstructor
public class UpdateUserRequest {
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
    
    @Positive(message = "Age must be positive")
    @Max(value = 120, message = "Age must be less than 120")
    private Integer age;
    
    @Pattern(regexp = "^[0-9]{10,11}$", message = "Phone must contain 10-11 digits")
    private String phone;
    
    @NotEmpty(message = "Roles cannot be empty")
    @Size(min = 1, max = 5, message = "Must have 1 to 5 roles")
    private Set<Role> roles;
}
```

### 6.3 MapStruct Mapper
```java
// ✅ Mapper Interface
@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User requestToEntity(CreateUserRequest request);
    
    UserResponse entityToResponse(User user);
    
    List<UserResponse> entitiesToResponses(List<User> users);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(UpdateUserRequest request, @MappingTarget User user);
}

// Usage dalam Service
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    
    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        User user = userMapper.requestToEntity(request);
        User savedUser = userRepository.save(user);
        return userMapper.entityToResponse(savedUser);
    }
}
```

---

## 7. Service Layer

### 7.1 Service Interface & Implementation
```java
// ✅ Service Interface
public interface UserService {
    
    UserResponse getUserById(UUID id);

}

// ✅ Service Implementation
@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    
    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        String.format("User with id %s not found", id)
                ));
        return userMapper.entityToResponse(user);
    }
    
}
```

### 7.2 Service Best Practices
```java
// ✅ Keep business logic trong service, không trong controller
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        // 1. Validate inventory
        for (OrderItemRequest item : request.getItems()) {
            inventoryService.validateStock(item.getProductId(), item.getQuantity());
        }
        
        // 2. Create order
        Order order = new Order();
        order.setStatus(OrderStatus.PENDING);
        order.setTotalAmount(calculateTotal(request.getItems()));
        Order savedOrder = orderRepository.save(order);
        
        // 3. Create order items
        List<OrderItem> orderItems = request.getItems().stream()
                .map(item -> createOrderItem(savedOrder, item))
                .toList();
        orderItemRepository.saveAll(orderItems);
        
        // 4. Deduct inventory
        inventoryService.deductStock(request.getItems());
        
        return mapToResponse(savedOrder);
    }
}
```

---

## 8. Controller Layer

### 8.1 Controller Structure
```java
// ✅ Đúng
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    
    private final UserService userService;
    
    // ============ GET ============
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        log.debug("Fetching user: {}", id);
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }
    
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        List<UserResponse> users = userService.getAllUsers(pageable);
        return ResponseEntity.ok(users);
    }
    
    // ============ POST ============
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        log.info("Creating new user with email: {}", request.getEmail());
        UserResponse user = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    
    // ============ PUT ============
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateUserRequest request) {
        
        log.info("Updating user: {}", id);
        UserResponse user = userService.updateUser(id, request);
        return ResponseEntity.ok(user);
    }
    
    // ============ DELETE ============
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        log.info("Deleting user: {}", id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}

// ✅ Admin Controller
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Slf4j
public class AdminUserController {
    
    private final UserService userService;
    
    @PutMapping("/{id}/role")
    public ResponseEntity<UserResponse> updateUserRole(
            @PathVariable UUID id,
            @RequestParam Role role) {
        
        log.warn("Changing user role: {} to {}", id, role);
        UserResponse user = userService.updateUserRole(id, role);
        return ResponseEntity.ok(user);
    }
}
```

### 8.2 Response Format
```java
// ✅ Consistent response format
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiSuccessResponse<T> {
    
    private int status;
    private String message;
    private T data;
    private LocalDateTime timestamp;
    
    public static <T> ApiSuccessResponse<T> success(T data, String message) {
        return ApiSuccessResponse.<T>builder()
                .status(HttpStatus.OK.value())
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
}

// Usage
@GetMapping("/{id}")
public ResponseEntity<ApiSuccessResponse<UserResponse>> getUserById(@PathVariable UUID id) {
    UserResponse user = userService.getUserById(id);
    return ResponseEntity.ok(ApiSuccessResponse.success(user, "User retrieved successfully"));
}
```

### 8.3 Security Annotations
```java
// ✅ Sử dụng @PreAuthorize cho authorization
@RestController
@RequestMapping("/api/admin/orders")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminOrderController {
    
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        // Chỉ ADMIN mới có thể access
        return ResponseEntity.ok(orderService.getAllOrders());
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable UUID id,
            @RequestParam OrderStatus status) {
        // Chỉ ADMIN mới có thể cập nhật status
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }
}

// ✅ Authenticaton required
@GetMapping("/profile")
@PreAuthorize("isAuthenticated()")
public ResponseEntity<UserResponse> getCurrentUserProfile() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    UUID userId = (UUID) auth.getPrincipal();
    return ResponseEntity.ok(userService.getUserById(userId));
}
```

---

## 9. Entity & JPA

### 9.1 Entity Structure
```java
// ✅ Entity with best practices
@Getter
@Setter
@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_email", columnList = "email", unique = true),
        @Index(name = "idx_status", columnList = "status")
})
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    
    // Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;
    
    // Required fields
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;
    
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;
    
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(name = "password", nullable = true)
    private String password;
    
    @Column(name = "phone", length = 20)
    private String phone;
    
    // Enum fields
    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;
    
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;
    
    @Column(name = "provider")
    @Enumerated(EnumType.STRING)
    private Provider provider;
    
    // Audit fields
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;
    
    // Relationships
    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private Set<Order> orders = new HashSet<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private Set<WishList> wishLists = new HashSet<>();
    
    // Timestamps
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
```

### 9.2 Relationships
```java
// ✅ One-to-One (User có một Profile)
@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    private String email;
    
    // Owner side: định nghĩa khóa ngoại
    @OneToOne(cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id", unique = true)
    private UserProfile profile;
}

@Entity
@Table(name = "user_profiles")
public class UserProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(name = "bio")
    private String bio;
    
    @Column(name = "avatar_url")
    private String avatarUrl;
    
    @Column(name = "phone_verified")
    private boolean phoneVerified;
    
    // Non-owner side: mappedBy để chỉ ra rằng User là owner
    @OneToOne(mappedBy = "profile", fetch = FetchType.LAZY)
    private User user;
}

// ✅ One-to-One (Bidirectional alternative)
// Nếu muốn query từ cả hai phía
@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    // Owner side
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", unique = true)
    private Invoice invoice;
}

@Entity
@Table(name = "invoices")
public class Invoice {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(name = "invoice_number", unique = true)
    private String invoiceNumber;
    
    @Column(name = "total_amount")
    private BigDecimal totalAmount;
    
    // Non-owner side
    @OneToOne(mappedBy = "invoice", fetch = FetchType.LAZY)
    private Order order;
}

// ✅ One-to-Many
@Entity
@Table(name = "users")
public class User {
    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private Set<Order> orders = new HashSet<>();
}

@Entity
@Table(name = "orders")
public class Order {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}

// ✅ Many-to-Many
@Entity
@Table(name = "users")
public class User {
    @ManyToMany
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
}

@Entity
@Table(name = "roles")
public class Role {
    @ManyToMany(mappedBy = "roles", fetch = FetchType.LAZY)
    private Set<User> users = new HashSet<>();
}
```

### 9.3 Repository
```java
// ✅ Repository Interface
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    
    // Query methods - tên phương thức rõ ràng
    Optional<User> findByEmail(String email);
    
    List<User> findByStatus(Status status);
    
    List<User> findByStatusAndRole(Status status, Role role);
    
    boolean existsByEmail(String email);
    
    // Custom @Query nếu cần logic phức tạp
    @Query("SELECT u FROM User u WHERE u.status = :status ORDER BY u.createdAt DESC")
    List<User> findActiveUsers(@Param("status") Status status);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long countByRole(@Param("role") Role role);
}
```

---

## 10. Security

### 10.1 Authentication & JWT
```java
// ✅ JWT Service
@Service
@RequiredArgsConstructor
@Slf4j
public class JwtService {
    
    @Value("${jwt.secret}")
    private String secretKey;
    
    @Value("${jwt.expiration}")
    private long jwtExpiration;
    
    @Value("${jwt.refresh-expiration}")
    private long refreshTokenExpiration;
    
    public String generateAccessToken(UUID userId) {
        return buildToken(userId, jwtExpiration);
    }
    
    public String generateRefreshToken(UUID userId) {
        return buildToken(userId, refreshTokenExpiration);
    }
    
    private String buildToken(UUID userId, long expiration) {
        return Jwts.builder()
                .subject(userId.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }
    
    public UUID extractUserId(String token) {
        try {
            String userId = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            
            return UUID.fromString(userId);
        } catch (JwtException e) {
            log.error("Invalid JWT token: {}", e.getMessage());
            throw new InvalidCredentialException("Invalid token");
        }
    }
    
    public boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}

// ✅ JWT Authentication Filter
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private final JwtService jwtService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = extractTokenFromHeader(request);
            
            if (token != null && jwtService.isTokenValid(token)) {
                UUID userId = jwtService.extractUserId(token);
                
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userId, null, new ArrayList<>());
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            log.error("Authentication error: {}", e.getMessage());
        }
        
        filterChain.doFilter(request, response);
    }
    
    private String extractTokenFromHeader(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }
}
```

### 10.2 Security Configuration
```java
// ✅ Security Config
@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
    
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final RestAuthenticationEntryPoint restAuthenticationEntryPoint;
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(restAuthenticationEntryPoint)
                )
                
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/public/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000", "https://yourdomain.com"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
```

---

## 11. Logging

### 11.1 Logging Levels
```java
// ✅ Đúng sử dụng logging levels
@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    
    public UserResponse createUser(CreateUserRequest request) {
        log.debug("Create user request received: {}", request.getEmail());
        
        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Attempt to create user with existing email: {}", request.getEmail());
            throw new ConflictException("Email already exists");
        }
        
        try {
            User user = userMapper.requestToEntity(request);
            User savedUser = userRepository.save(user);
            
            log.info("User created successfully: {}", savedUser.getId());
            return userMapper.entityToResponse(savedUser);
            
        } catch (Exception e) {
            log.error("Error creating user: {}", request.getEmail(), e);
            throw new BusinessException("Failed to create user");
        }
    }
}
```

### 11.2 Logging Guidelines
- **DEBUG**: Chi tiết về execution flow, biến values, parameters
- **INFO**: Thông báo important events (user creation, payment success)
- **WARN**: Cảnh báo về unusual situations (duplicate attempts, threshold exceeded)
- **ERROR**: Errors cần investigation (exceptions, failed operations)

```java
// ✅ Log meaningful information
log.debug("Processing payment for order: {}", orderId);
log.info("Payment completed successfully: orderId={}, amount={}", orderId, amount);
log.warn("Inventory low for product: {}, remaining: {}", productId, remaining);
log.error("Payment gateway error: {}", ex.getMessage(), ex);

// ❌ Avoid
log.info("start"); // không rõ
log.debug(user); // có thể expose sensitive data
```

---

## 12. Comments & Documentation

### 12.1 Code Comments
```java
// ✅ Meaningful comments
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    
    /**
     * Process payment for an order.
     * 
     * @param orderId the order ID to process payment for
     * @param paymentRequest payment details from client
     * @return PaymentResponse with transaction details
     * @throws PaymentException if payment fails
     */
    @Transactional
    public PaymentResponse processPayment(UUID orderId, PaymentRequest paymentRequest) {
        // Validate order exists and is in pending state
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));
        
        if (!order.getStatus().equals(OrderStatus.PENDING)) {
            throw new BusinessException("Order is not in pending state");
        }
        
        // Call payment gateway API
        PaymentGatewayResponse gatewayResponse = paymentGateway.charge(
                paymentRequest.getAmount(),
                paymentRequest.getCardToken()
        );
        
        // Update order status
        order.setStatus(OrderStatus.PAID);
        orderRepository.save(order);
        
        return mapResponse(gatewayResponse);
    }
    
    // ❌ Avoid unnecessary comments
    // Set order status to paid
    order.setStatus(OrderStatus.PAID);
}
```

### 12.2 JavaDoc
```java
// ✅ Comprehensive JavaDoc for public APIs
/**
 * UserService provides business logic for user management.
 * Handles user CRUD operations, authentication, and authorization.
 * 
 * @author ToyZa Team
 * @version 1.0
 */
public interface UserService {
    
    /**
     * Retrieves a user by their unique identifier.
     * 
     * @param id the UUID of the user to retrieve
     * @return UserResponse containing user details
     * @throws UserNotFoundException if user with given ID doesn't exist
     */
    UserResponse getUserById(UUID id);
    
    /**
     * Creates a new user account.
     * 
     * Validates email uniqueness and password requirements.
     * Encrypts password using BCrypt before storing.
     * 
     * @param request CreateUserRequest with user details
     * @return UserResponse of the created user
     * @throws ConflictException if email already exists
     * @throws InvalidCredentialException if password doesn't meet requirements
     */
    UserResponse createUser(CreateUserRequest request);
}
```

---

## 13. Git Workflow

### 13.1 Commit Message Format
```
<type>(<scope>): <subject>

<body>

<footer>

Types:
- feat: A new feature
- fix: A bug fix
- refactor: Code change that neither fixes a bug nor adds a feature
- style: Changes that don't affect code meaning (formatting, etc.)
- test: Adding or updating tests
- docs: Documentation only changes
- chore: Changes to build process, dependencies, etc.

Examples:
✅ feat(auth): add JWT token refresh mechanism
✅ fix(payment): handle expired card scenarios
✅ refactor(user-service): extract validation logic
✅ docs(readme): update API documentation
```

### 13.2 Branch Naming
```
Format: <type>/<description>

Types:
- feature/: New feature
- bugfix/: Bug fix
- hotfix/: Critical production fix
- refactor/: Code refactoring
- test/: Testing related
- docs/: Documentation

Examples:
✅ feature/user-authentication
✅ bugfix/payment-gateway-timeout
✅ hotfix/security-vulnerability
✅ refactor/service-layer
```

### 13.3 Pull Request Guidelines
- Mô tả chi tiết các thay đổi
- Reference relevant issues
- Self-review trước khi request review
- Ensure CI/CD passes
- Minimum 1 approval trước merge
- Squash commits nếu cần

```markdown
## Description
Brief description of changes

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Breaking change

## How to Test
Steps to verify the changes

## Screenshots/Logs
(if applicable)

## Checklist
- [ ] Code follows style guidelines
- [ ] Tests added/updated
- [ ] Documentation updated
- [ ] No breaking changes
```

---

## 14. Performance Best Practices

### 14.1 Database Optimization
```java
// ✅ Use pagination
@GetMapping
public ResponseEntity<Page<UserResponse>> getAllUsers(Pageable pageable) {
    return ResponseEntity.ok(
            userService.getAllUsers(pageable).map(userMapper::entityToResponse)
    );
}

// ✅ Use projection untuk query phức tạp
@Query("SELECT new com.toyza.dto.UserDTO(u.id, u.firstName, u.lastName) FROM User u")
List<UserDTO> getAllUsersSummary();

// ✅ Use fetch = FetchType.LAZY cho relationships
@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
private Set<Order> orders = new HashSet<>();

// ❌ Avoid N+1 queries
// Sai: vòng lặp query từng user's orders
// Đúng: sử dụng JOIN FETCH hay @EntityGraph
```

### 14.2 Caching
```java
// ✅ Cache static data
@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {
    
    private final CategoryRepository categoryRepository;
    private static final Map<UUID, CategoryResponse> CACHE = new ConcurrentHashMap<>();
    
    @Cacheable(value = "categories", key = "#id")
    public CategoryResponse getCategoryById(UUID id) {
        return categoryRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));
    }
    
    @CacheEvict(value = "categories", key = "#id")
    public void invalidateCategoryCache(UUID id) {
        log.info("Invalidated cache for category: {}", id);
    }
}
```

---

## 15. Testing Standards

### 15.1 Unit Tests
```java
// ✅ Unit test structure
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private UserMapper userMapper;
    
    @InjectMocks
    private UserServiceImpl userService;
    
    @Test
    void testGetUserById_Success() {
        // Arrange
        UUID userId = UUID.randomUUID();
        User user = User.builder().id(userId).email("test@test.com").build();
        UserResponse expectedResponse = UserResponse.builder().id(userId).email("test@test.com").build();
        
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userMapper.entityToResponse(user)).thenReturn(expectedResponse);
        
        // Act
        UserResponse result = userService.getUserById(userId);
        
        // Assert
        assertEquals(expectedResponse, result);
        verify(userRepository, times(1)).findById(userId);
    }
    
    @Test
    void testGetUserById_NotFound() {
        // Arrange
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(UserNotFoundException.class, () -> userService.getUserById(userId));
    }
}
```

### 15.2 Integration Tests
```java
// ✅ Integration test
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("User Controller Integration Tests")
class UserControllerIntegrationTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    void testCreateUser_Success() throws Exception {
        // Arrange
        CreateUserRequest request = CreateUserRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john@test.com")
                .password("SecurePass123")
                .build();
        
        // Act & Assert
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.email").value("john@test.com"));
        
        assertTrue(userRepository.existsByEmail("john@test.com"));
    }
}
```

---

## Checklist Trước Khi Commit

- [ ] Code follows naming conventions
- [ ] Code is properly indented (4 spaces)
- [ ] All imports are organized
- [ ] No unused imports
- [ ] Meaningful comments/documentation added
- [ ] Exception handling is appropriate
- [ ] Logging levels are correct
- [ ] No hardcoded values (use configuration)
- [ ] DTOs have proper validation
- [ ] Security annotations present (if needed)
- [ ] Unit tests added
- [ ] No debug code left behind
- [ ] Commit message follows format
- [ ] Code builds successfully

---

## References

- Spring Boot Documentation: https://spring.io/projects/spring-boot
- MapStruct: https://mapstruct.org/
- Lombok: https://projectlombok.org/
- JWT: https://jwt.io/
- Google Java Style Guide: https://google.github.io/styleguide/javaguide.html

---

**Phiên bản**: 1.0  
**Cập nhật lần cuối**: January 2026  
**Duy trì bởi**: ToyZa Development Team
