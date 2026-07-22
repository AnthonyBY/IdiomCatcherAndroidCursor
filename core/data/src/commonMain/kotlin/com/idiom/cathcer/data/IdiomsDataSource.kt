package com.idiom.cathcer.data

import com.idiom.cathcer.data.idioms.AnimalsIdioms
import com.idiom.cathcer.data.idioms.BaseballIdioms
import com.idiom.cathcer.data.idioms.BodyPartsIdioms
import com.idiom.cathcer.data.idioms.ClothesIdioms
import com.idiom.cathcer.data.idioms.ColorsIdioms
import com.idiom.cathcer.data.idioms.CommunicationIdioms
import com.idiom.cathcer.data.idioms.FinanceIdioms
import com.idiom.cathcer.data.idioms.FoodIdioms
import com.idiom.cathcer.data.idioms.LatinIdioms
import com.idiom.cathcer.data.idioms.MoneyIdioms
import com.idiom.cathcer.data.idioms.TechIdioms
import com.idiom.cathcer.data.idioms.TrumpIdioms
import com.idiom.cathcer.data.idioms.UkraineIdioms
import com.idiom.cathcer.data.idioms.WeatherIdioms
import com.idiom.cathcer.data.idioms.WorkIdioms
import com.idiom.cathcer.data.model.IdiomSet

object IdiomsDataSource {
    
    fun getAllIdiomSets(): List<IdiomSet> = listOf(
        latinSet,
        foodSet,
        trumpSet,
        financeSet,
        workSet,
        techSet,
        animalsSet,
        weatherSet,
        baseballSet1,
        baseballSet2,
        bodyPartSet,
        moneySet,
        clothesSet,
        commSet,
        colorsSet,
        ukraineSet,
    )

    val animalsSet = IdiomSet(
        id = "1",
        name = "Animals",
        coverImage = "animalCover",
        idioms = AnimalsIdioms.animals
    )

    val foodSet = IdiomSet(
        id = "2",
        name = "Food",
        coverImage = "foodCover",
        idioms = FoodIdioms.food
    )

    val latinSet = IdiomSet(
        id = "3",
        name = "Latin",
        coverImage = "latinCover",
        idioms = LatinIdioms.latin
    )

    val weatherSet = IdiomSet(
        id = "4",
        name = "Weather",
        coverImage = "weatherCover",
        idioms = WeatherIdioms.weather,
    )

    val bodyPartSet = IdiomSet(
        id = "5",
        name = "Body Part",
        coverImage = "bodyPartCover",
        idioms = BodyPartsIdioms.bodyParts,
    )

    val moneySet = IdiomSet(
        id = "6",
        name = "Money",
        coverImage = "moneyCover",
        idioms = MoneyIdioms.money,
    )

    val clothesSet = IdiomSet(
        id = "7",
        name = "Clothes",
        coverImage = "clothCover",
        idioms = ClothesIdioms.clothes,
    )

    val baseballSet1 = IdiomSet(
        id = "8",
        name = "Baseball (A-H)",
        coverImage = "baseballCover",
        idioms = BaseballIdioms.baseball1,
    )

    val baseballSet2 = IdiomSet(
        id = "9",
        name = "Baseball (I-Z)",
        coverImage = "baseballCover",
        idioms = BaseballIdioms.baseball2,
    )

    val workSet = IdiomSet(
        id = "10",
        name = "Work",
        coverImage = "workCover",
        idioms = WorkIdioms.work,
    )

    val techSet = IdiomSet(
        id = "11",
        name = "Technology",
        coverImage = "techCover",
        idioms = TechIdioms.tech,
    )

    val commSet = IdiomSet(
        id = "12",
        name = "Communication",
        coverImage = "commCover",
        idioms = CommunicationIdioms.communication,
    )

    val trumpSet = IdiomSet(
        id = "13",
        name = "Donald Trump",
        coverImage = "trumpCover",
        idioms = TrumpIdioms.trump,
    )

    val ukraineSet = IdiomSet(
        id = "14",
        name = "Ukraine",
        coverImage = "ukraineCover",
        idioms = UkraineIdioms.ukraine,
    )

    val financeSet = IdiomSet(
        id = "15",
        name = "Finance",
        coverImage = "financeCover",
        idioms = FinanceIdioms.finance,
    )

    val colorsSet = IdiomSet(
        id = "16",
        name = "Colors",
        coverImage = "colorCover",
        idioms = ColorsIdioms.colors
    )

    val comingSoonSet = IdiomSet(
        id = "999",
        name = "Coming Soon",
        coverImage = "comingSoonCover",
        idioms = emptyList(),
        isComingSoon = true
    )
}

