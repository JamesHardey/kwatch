package com.jcoding.kwatch.domain.model

import com.jcoding.kwatch.data.dto.CastMember
import com.jcoding.kwatch.data.dto.CrewMember

data class Cast(
    val id: Int,
    val cast: List<CastMember>,
    val crew: List<CrewMember>
)
