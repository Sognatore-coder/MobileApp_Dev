/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.lunchtray

import androidx.annotation.StringRes

enum class LunchTrayScreen(val route: String, @StringRes val titleRes: Int) {
    Start("start", R.string.app_name),
    Entree("entree", R.string.choose_entree),
    SideDish("side_dish", R.string.choose_side_dish),
    Accompaniment("accompaniment", R.string.choose_accompaniment),
    Checkout("checkout", R.string.order_checkout)
}
