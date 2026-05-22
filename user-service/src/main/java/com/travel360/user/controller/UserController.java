package com.travel360.user.controller;

import com.travel360.user.dto.UserRequest;
import com.travel360.user.dto.UserResponse;
import com.travel360.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "User management endpoints")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new user")
    public EntityModel<UserResponse> create(@Valid @RequestBody UserRequest req) {
        UserResponse response = userService.create(req);
        return EntityModel.of(response,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getById(response.getUserId())).withSelfRel(),
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getAll(Pageable.unpaged())).withRel("all-users"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a user by ID")
    public EntityModel<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserRequest req) {
        UserResponse response = userService.update(id, req);
        return EntityModel.of(response,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getById(id)).withSelfRel());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a user by ID")
    public EntityModel<UserResponse> getById(@PathVariable Long id) {
        UserResponse response = userService.getById(id);
        return EntityModel.of(response,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getById(id)).withSelfRel(),
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getAll(Pageable.unpaged())).withRel("all-users"));
    }

    @GetMapping
    @Operation(summary = "Get all users (paginated)")
    public Page<UserResponse> getAll(Pageable pageable) {
        return userService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a user by ID")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
