package dev.section.cirrus.domain.mapper

import dev.section.cirrus.data.remote.dto.ConditionDto
import dev.section.cirrus.domain.model.WeatherCondition

fun ConditionDto.toCondition(): WeatherCondition = WeatherCondition.fromCode(code)
