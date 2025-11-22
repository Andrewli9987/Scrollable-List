package Model

import androidx.annotation.StringRes
import androidx.annotation.DrawableRes

data class Team(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
