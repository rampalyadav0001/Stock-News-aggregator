package com.marketpulse.user.dto;

import jakarta.validation.constraints.NotBlank;

public record PreferenceRequest(@NotBlank String defaultMarket, boolean darkMode) {
}

