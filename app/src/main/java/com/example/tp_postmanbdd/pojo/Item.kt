package com.example.tp_postmanbdd.pojo

import com.google.gson.annotations.SerializedName

data class Item(

	@field:SerializedName("etudiants")
	val etudiants: List<EtudiantsItem?>? = null
)