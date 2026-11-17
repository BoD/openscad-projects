/*
 * This source is part of the
 *      _____  ___   ____
 *  __ / / _ \/ _ | / __/___  _______ _
 * / // / , _/ __ |/ _/_/ _ \/ __/ _ `/
 * \___/_/|_/_/ |_/_/ (_)___/_/  \_, /
 *                              /___/
 * repository.
 *
 * Copyright (C) 2025-present Benoit 'BoD' Lubek (BoD@JRAF.org)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

@file:Suppress("UnnecessaryVariable")

package org.jraf.k2o.projects.phonegamepadholder

import androidx.compose.runtime.Composable
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import org.jraf.k2o.dsl.openScad
import org.jraf.k2o.projects.TMP_FOLDER
import org.jraf.k2o.shapes.ExtrudedRoundedSquare
import org.jraf.k2o.shapes.TetrisLogo
import org.jraf.k2o.stdlib.Cube
import org.jraf.k2o.stdlib.color
import org.jraf.k2o.stdlib.difference
import org.jraf.k2o.stdlib.rotate
import org.jraf.k2o.stdlib.translate
import org.jraf.k2o.stdlib.union
import org.jraf.k2o.units.Angle.Companion.deg
import org.jraf.k2o.units.Length.Companion.cm
import org.jraf.k2o.units.Length.Companion.mm

@Composable
private fun PhoneGamepadHolder() {
  // Coordinates system assumes the phone is flat on a table, screen up, top of the phone is +Y, right side is +X

  val phoneSizeX = 78.7.mm
  val phoneSizeZ = 10.3.mm
  val phoneSizeWithKickstandZ = 14.9.mm

  val gamepadSizeX = 72.1.mm
  val gamepadSizeY = 42.8.mm
  val gamepadSizeZ = 12.1.mm

  val phoneGamepadSeparatorSizeY = 1.mm

  val holderThickness = 1.4.mm

  val holderSizeX = maxOf(phoneSizeX, gamepadSizeX) + holderThickness * 2
  val holderSizeY = gamepadSizeY + phoneGamepadSeparatorSizeY + 44.mm + holderThickness
  val holderSizeZ = maxOf(phoneSizeWithKickstandZ, gamepadSizeZ) + holderThickness * 2

  val gamepadZPaddingSizeZ = holderSizeZ - holderThickness * 2 - gamepadSizeZ

  difference {
    union {
      difference {
        // Outer shell
        Cube(
          x = holderSizeX,
          y = holderSizeY,
          z = holderSizeZ,
        )

        // Carve out space for phone and gamepad
        translate(
          x = -holderThickness,
          y = holderThickness,
          z = holderThickness,
        ) {
          Cube(
            x = holderSizeX,
            y = holderSizeY,
            z = holderSizeZ - holderThickness * 2,
          )
        }

        // Gamepad window
        val gamepadWindowBorderRight = 4.8.mm
        val gamepadWindowBorderTop = 8.mm
        val gamepadWindowBorderBottom = 8.mm
        translate(
          y = gamepadWindowBorderBottom,
          z = holderSizeZ - holderThickness * 2,
        ) {
          ExtrudedRoundedSquare(
            x = gamepadSizeX - gamepadWindowBorderRight + (holderSizeX - gamepadSizeX) / 2,
            y = gamepadSizeY - gamepadWindowBorderTop - gamepadWindowBorderBottom,
            z = holderThickness * 4,
            topRightRadius = 2.mm,
            bottomRightRadius = 2.mm,
          )
        }

        // Phone window
        val phoneWindowBorderRight = 4.mm
        val phoneWindowBorderBottom = 4.mm
        translate(
          y = gamepadSizeY + phoneGamepadSeparatorSizeY + phoneWindowBorderBottom,
          z = holderSizeZ - holderThickness * 2,
        ) {
          ExtrudedRoundedSquare(
            x = phoneSizeX - phoneWindowBorderRight,
            y = holderSizeY - gamepadSizeY - phoneGamepadSeparatorSizeY - phoneWindowBorderBottom + holderThickness,
            z = holderThickness * 4,
            bottomRightRadius = 2.mm,
          )
        }
      }

      // Separator between phone and gamepad
      translate(
        y = gamepadSizeY,
        z = holderThickness,
      ) {
        Cube(
          x = holderSizeX - holderThickness,
          y = phoneGamepadSeparatorSizeY,
          z = holderSizeZ - holderThickness * 2,
        )
      }

      // Gamepad Z padding
      translate(
        y = holderThickness,
        z = holderThickness,
      ) {
        color("red") {
          Cube(
            x = holderSizeX - holderThickness,
            y = gamepadSizeY - holderThickness,
            z = gamepadZPaddingSizeZ,
          )
        }
      }

      // Gamepad X padding
      val gamepadXPaddingSizeX = (holderSizeX - gamepadSizeX) / 2
      translate(
        x = holderSizeX - gamepadXPaddingSizeX - holderThickness,
        y = holderThickness,
        z = holderThickness,
      ) {
        color("blue") {
          Cube(
            x = gamepadXPaddingSizeX,
            y = gamepadSizeY - holderThickness,
            z = holderSizeZ - holderThickness * 2,
          )
        }
      }

      // Gamepad rail A
      val buttonSize = 2.4.mm
      val gamepadRailSizeZ = (gamepadSizeZ - buttonSize) / 2
      translate(
        y = holderThickness,
        z = holderThickness + gamepadZPaddingSizeZ,
      ) {
        color("cyan") {
          Cube(
            x = holderSizeX - holderThickness,
            y = 1.mm,
            z = gamepadRailSizeZ,
          )
        }
      }

      // Gamepad rail B
      translate(
        y = holderThickness,
        z = holderThickness + gamepadZPaddingSizeZ + gamepadRailSizeZ + buttonSize,
      ) {
        color("cyan") {
          Cube(
            x = holderSizeX - holderThickness,
            y = 1.mm,
            z = gamepadRailSizeZ,
          )
        }
      }


      // Phone Z padding A
      val kickstandSizeZ = phoneSizeWithKickstandZ - phoneSizeZ
      val phoneZPaddingASizeX = holderSizeX - holderThickness
      val phoneZPaddingASizeZ = kickstandSizeZ
      val kickstandBorderYBottom = 10.8.mm
      translate(
        y = gamepadSizeY + phoneGamepadSeparatorSizeY,
        z = holderThickness,
      ) {
        color("green") {
          Cube(
            x = phoneZPaddingASizeX,
            y = kickstandBorderYBottom,
            z = phoneZPaddingASizeZ,
          )
        }
      }

      // Phone Z padding B
      val kickstandSizeY = 16.mm
      val phoneZPaddingBSizeX = phoneZPaddingASizeX
      val phoneZPaddingBSizeZ = phoneZPaddingASizeZ
      val phoneZPaddingBSizeY = holderSizeY - gamepadSizeY - phoneGamepadSeparatorSizeY - kickstandBorderYBottom - kickstandSizeY
      translate(
        y = gamepadSizeY + phoneGamepadSeparatorSizeY + kickstandBorderYBottom + kickstandSizeY,
        z = holderThickness,
      ) {
        color("yellow") {
          Cube(
            x = phoneZPaddingBSizeX,
            y = phoneZPaddingBSizeY,
            z = phoneZPaddingBSizeZ,
          )
        }
      }

      // Bottom part for a better grip
      val bottomPartSizeY = 1.cm
      translate(
        y = -bottomPartSizeY,
      ) {
        color("orange") {
          ExtrudedRoundedSquare(
            x = holderSizeX,
            y = bottomPartSizeY,
            z = holderSizeZ,
            bottomLeftRadius = bottomPartSizeY,
            bottomRightRadius = bottomPartSizeY,
          )
        }
      }
    }

    // Gamepad access cutout
    val gamepadAccessCutoutSizeY = 20.mm
    val gamepadAccessCutoutSizeZ = 7.mm
    translate(
      y = (gamepadSizeY - gamepadAccessCutoutSizeY) / 2,
      z = holderThickness + gamepadZPaddingSizeZ + (gamepadSizeZ - gamepadAccessCutoutSizeZ) / 2,
    ) {
      translate(
        x = holderSizeX / 2,
        z = gamepadAccessCutoutSizeZ / 2,
      ) {
        rotate(
          y = 90.deg,
        ) {
          translate(
            x = -gamepadAccessCutoutSizeZ / 2,
            z = -holderSizeX / 2,
          ) {
            ExtrudedRoundedSquare(
              x = gamepadAccessCutoutSizeZ,
              y = gamepadAccessCutoutSizeY,
              z = holderSizeX,
              radius = 2.mm,
            )
          }
        }
      }
    }

    val logoWidth = holderSizeX / 1.1
    val logoHeight = logoWidth / 13.5
    val logoThickness = holderThickness / 3
    // Logo 1
    translate(
      x = holderSizeX / 2,
      y = -1.mm,
      z = holderSizeZ - logoThickness,
    ) {
      TetrisLogo(
        width = logoWidth,
        thickness = logoThickness,
      )
    }

    // Logo 2
    translate(
      x = holderSizeX / 2,
      y = gamepadSizeY - logoHeight / 2 + holderThickness,
      z = holderSizeZ - logoThickness,
    ) {
      rotate(z = 180.deg) {
        TetrisLogo(
          width = logoWidth,
          thickness = logoThickness,
        )
      }
    }

  }
}

fun main() {
  openScad(SystemFileSystem.sink(Path(TMP_FOLDER, "PhoneGamepadHolder.scad")).buffered(), .1, .1) {
    PhoneGamepadHolder()
  }
}
