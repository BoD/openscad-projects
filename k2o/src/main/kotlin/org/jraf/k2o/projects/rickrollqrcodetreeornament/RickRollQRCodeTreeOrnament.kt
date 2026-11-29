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

package org.jraf.k2o.projects.rickrollqrcodetreeornament

import androidx.compose.runtime.Composable
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import org.jraf.k2o.dsl.openScad
import org.jraf.k2o.projects.TMP_FOLDER
import org.jraf.k2o.stdlib.Color
import org.jraf.k2o.stdlib.Cube
import org.jraf.k2o.stdlib.Cylinder
import org.jraf.k2o.stdlib.Import
import org.jraf.k2o.stdlib.color
import org.jraf.k2o.stdlib.difference
import org.jraf.k2o.stdlib.linearExtrude
import org.jraf.k2o.stdlib.resize
import org.jraf.k2o.stdlib.rotate
import org.jraf.k2o.stdlib.translate
import org.jraf.k2o.units.Angle.Companion.deg
import org.jraf.k2o.units.Length
import org.jraf.k2o.units.Length.Companion.cm
import org.jraf.k2o.units.Length.Companion.mm
import org.jraf.k2o.units.Length.Companion.times

@Composable
private fun RickRollQRCodeTreeOrnament() {
  val lengthXY = 4.cm
  val lengthZ = 4.mm
  val onePixelSize = lengthXY / 23

  difference {
    Cube(lengthXY, lengthXY, lengthZ)

    linearExtrude(height = lengthZ) {
      resize(x = onePixelSize * 21, auto = true) {
        Import("/Users/bod/gitrepo/openscad-projects/k2o/src/main/resources/rickrollqr.svg")
      }
    }
  }

  color(Color.Blue) {
    val threadPieceLengthX = lengthZ / 2
    val threadPieceDiameter = lengthZ
    translate(
      x = lengthXY / 2 - threadPieceLengthX / 2,
      y = lengthXY + threadPieceDiameter / 2 - threadPieceDiameter / 2,
      z = threadPieceDiameter / 2 + lengthZ / 2 - threadPieceDiameter / 2,
    ) {
      rotate(y = 90.deg) {
        difference {
          Cylinder(
            diameter = threadPieceDiameter,
            height = threadPieceLengthX,
            center = false,
          )
          Cylinder(
            diameter = threadPieceDiameter * .6,
            height = threadPieceLengthX,
            center = false,
          )
          translate(-threadPieceDiameter / 2, -threadPieceDiameter / 2) {
            Cube(
              x = threadPieceDiameter,
              y = threadPieceDiameter / 2,
              z = threadPieceLengthX,
            )
          }
        }
      }
    }
  }

  val holderLengthYLarge = .6.mm
  val holderLengthYSmall = .4.mm
  HorizontalHolder(
    x = onePixelSize,
    y = 4 * onePixelSize + onePixelSize / 2 - holderLengthYLarge / 2,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYLarge,
  )

  HorizontalHolder(
    x = 7 * onePixelSize,
    y = 4 * onePixelSize + onePixelSize / 2 - holderLengthYLarge / 2,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYLarge,
  )

  HorizontalHolder(
    x = onePixelSize,
    y = 18 * onePixelSize + onePixelSize / 2 - holderLengthYLarge / 2,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYLarge,
  )

  HorizontalHolder(
    x = 7 * onePixelSize,
    y = 18 * onePixelSize + onePixelSize / 2 - holderLengthYLarge / 2,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYLarge,
  )

  HorizontalHolder(
    x = 15 * onePixelSize,
    y = 18 * onePixelSize + onePixelSize / 2 - holderLengthYLarge / 2,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYLarge,
  )

  HorizontalHolder(
    x = 21 * onePixelSize,
    y = 18 * onePixelSize + onePixelSize / 2 - holderLengthYLarge / 2,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYLarge,
  )

  HorizontalHolder(
    x = 10 * onePixelSize,
    y = 16 * onePixelSize,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYSmall,
  )

  HorizontalHolder(
    x = 11 * onePixelSize,
    y = 15 * onePixelSize,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYSmall,
  )

  HorizontalHolder(
    x = 17 * onePixelSize,
    y = 12 * onePixelSize,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYSmall,
  )

  HorizontalHolder(
    x = 18 * onePixelSize,
    y = 11 * onePixelSize,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYSmall,
  )

  HorizontalHolder(
    x = 16 * onePixelSize,
    y = 6 * onePixelSize,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYSmall,
  )

  HorizontalHolder(
    x = 17 * onePixelSize,
    y = 6 * onePixelSize - holderLengthYSmall,
    onePixelSize = onePixelSize,
    lengthZ = lengthZ,
    lengthY = holderLengthYSmall,
  )

}

@Composable
private fun HorizontalHolder(x: Length, y: Length, onePixelSize: Length, lengthZ: Length, lengthY: Length) {
  translate(x = x, y = y) {
    color(Color.Red) {
      Cube(onePixelSize, lengthY, lengthZ)
    }
  }
}

fun main() {
  openScad(SystemFileSystem.sink(Path(TMP_FOLDER, "RickRollQRCodeTreeOrnament.scad")).buffered(), .1, .1) {
    RickRollQRCodeTreeOrnament()
  }
}
