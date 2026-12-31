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

@file:Suppress("SameParameterValue", "WrapUnaryOperator")

package org.jraf.k2o.projects.cableangle

import androidx.compose.runtime.Composable
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import org.jraf.k2o.dsl.openScad
import org.jraf.k2o.projects.TMP_FOLDER
import org.jraf.k2o.stdlib.Circle
import org.jraf.k2o.stdlib.Color
import org.jraf.k2o.stdlib.Cube
import org.jraf.k2o.stdlib.Square
import org.jraf.k2o.stdlib.color
import org.jraf.k2o.stdlib.difference
import org.jraf.k2o.stdlib.linearExtrude
import org.jraf.k2o.stdlib.rotate
import org.jraf.k2o.stdlib.rotateExtrude
import org.jraf.k2o.stdlib.translate
import org.jraf.k2o.stdlib.union
import org.jraf.k2o.units.Angle.Companion.deg
import org.jraf.k2o.units.Length
import org.jraf.k2o.units.Length.Companion.cm
import org.jraf.k2o.units.Length.Companion.mm

@Composable
fun CableAngle() {
  val cableDiameter = 3.mm
  val thickness = .5.mm
  val ringRadius = 1.5.cm
  val extensionLength = 3.mm

  difference {
    union {
      rotateExtrude(90.deg) {
        translate(x = ringRadius) {
          CrossSection(cableDiameter, thickness)
        }
      }

      translate(x = ringRadius) {
        rotate(x = 90.deg) {
          linearExtrude(height = extensionLength) {
            CrossSection(cableDiameter, thickness)
          }
        }
      }

      rotate(z = -90.deg) {
        translate(x = -ringRadius) {
          rotate(x = 90.deg) {
            linearExtrude(height = extensionLength) {
              CrossSection(cableDiameter, thickness)
            }
          }
        }
      }
    }

    color(Color.Red) {
      translate(z = -.5.cm - (cableDiameter + thickness) / 2) {
        Cube(x = ringRadius * 4, y = ringRadius * 4, z = 1.cm, center = true)
      }
    }
  }
}

@Composable
private fun CrossSection(cableDiameter: Length, thickness: Length) {
  difference {
    Circle(diameter = cableDiameter + thickness * 2)
    Circle(diameter = cableDiameter)
    rotate(z = 45.deg) {
      Square(width = cableDiameter + thickness * 2, center = false)
    }
  }
}

fun main() {
  openScad(
    sink = SystemFileSystem.sink(Path(TMP_FOLDER, "cable-angle.scad")).buffered(),
    fa = .1,
    fs = .1,
  ) {
    CableAngle()
  }
}
