package com.kns.consolidadordeinvestimentos.controller;

import java.util.UUID;

public record CreateUserDto(
                            String username,
                            String email,
                            String password)
{}
