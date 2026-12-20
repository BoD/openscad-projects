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

package org.jraf.k2o.projects.pixelwatchholder

import androidx.compose.runtime.Composable
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import org.jraf.k2o.dsl.openScad
import org.jraf.k2o.projects.TMP_FOLDER
import org.jraf.k2o.shapes.SphericalSegment
import org.jraf.k2o.stdlib.Color
import org.jraf.k2o.stdlib.Cube
import org.jraf.k2o.stdlib.Cylinder
import org.jraf.k2o.stdlib.Sphere
import org.jraf.k2o.stdlib.color
import org.jraf.k2o.stdlib.difference
import org.jraf.k2o.stdlib.intersection
import org.jraf.k2o.stdlib.resize
import org.jraf.k2o.stdlib.rotate
import org.jraf.k2o.stdlib.translate
import org.jraf.k2o.stdlib.union
import org.jraf.k2o.units.Angle.Companion.deg
import org.jraf.k2o.units.Length
import org.jraf.k2o.units.Length.Companion.cm
import org.jraf.k2o.units.Length.Companion.mm

@Composable
fun PixelWatchHolder() {
  val thickness = 1.mm

  val xYDiameterOuter = 34.8.mm
  val zDiameterOuter = 27.mm

  val xYDiameterInner = xYDiameterOuter - thickness * 2
  val zDiameterInner = zDiameterOuter - thickness * 2

  val section = 10.2.mm

  val cableDent = 3.mm

  val slantAngle = -10.deg

  rotate(x = slantAngle) {
    rotate(y = 45.deg) {
      rotate(x = -90.deg) {
        Ring(
          thickness = thickness,
          xYDiameterOuter = xYDiameterOuter,
          zDiameterOuter = zDiameterOuter,
          xYDiameterInner = xYDiameterInner,
          zDiameterInner = zDiameterInner,
          section = section,
          cableDent = cableDent,
        )
      }
    }
  }

  // Stand
  val standZAdjustment = .1.mm
  val standYAdjustment = 4.7.mm
  translate(
    y = xYDiameterOuter / 2 - standYAdjustment,
    z = -xYDiameterOuter / 2 + standZAdjustment,
  ) {
    color(Color.Orange) {
      Cylinder(
        diameter = xYDiameterOuter,
        height = thickness,
      )
    }

    // Cable holder
    val cableHolderLength = 6.mm
    val cableHolderThickness = .5.mm
    color(Color.Gray) {
      translate(
        y = xYDiameterOuter / 2,
        z = (cableDent + cableHolderThickness * 2) / 2 + thickness - cableHolderThickness,
      ) {
        rotate(x = 90.deg) {
          difference {
            Cylinder(
              height = cableHolderLength,
              diameter = cableDent + cableHolderThickness * 2,
            )
            Cylinder(
              height = cableHolderLength,
              diameter = cableDent,
            )

            translate(z = cableHolderLength / 2, y = (cableDent + cableHolderThickness * 2) / 2 + cableHolderThickness * 2) {
              Cube(
                x = cableDent + cableHolderThickness * 2,
                y = cableDent + cableHolderThickness * 2,
                z = cableHolderLength,
                center = true,
              )
            }
          }
        }
      }
    }


    // Support
    val supportYLength = 5.56.mm
    val supportYAdjustment = -.95.cm
    translate(
      x = -thickness / 2,
      y = supportYAdjustment,
    ) {
      intersection {
        color(Color.Magenta) {
          Cube(
            x = thickness,
            y = supportYLength,
            z = 5.cm,
          )
        }

        color(Color.Cyan) {
          rotate(x = slantAngle) {
            Cube(
              x = thickness,
              y = supportYLength,
              z = 5.cm,
            )
          }
        }
      }
    }
  }

}

@Composable
private fun Ring(
  thickness: Length,
  xYDiameterOuter: Length,
  zDiameterOuter: Length,
  xYDiameterInner: Length,
  zDiameterInner: Length,
  section: Length,
  cableDent: Length,
) {
  difference {
    union {
      // Ring
      difference {
        SphericalSegment(
          xYDiameter = xYDiameterOuter,
          zDiameter = zDiameterOuter,
          section = section,
        )

        translate(z = -zDiameterOuter / 4 - zDiameterOuter / 16) {
          Cube(
            x = xYDiameterOuter,
            y = xYDiameterOuter,
            z = zDiameterOuter / 2,
            center = true,
          )
        }

        SphericalSegment(
          xYDiameter = xYDiameterInner,
          zDiameter = zDiameterInner,
          section = section,
        )
      }

      // Back
      color(Color.Red) {
        intersection {
          resize(z = zDiameterOuter, auto = false) {
            Sphere(diameter = xYDiameterOuter)
          }
          translate(
            z = thickness / 2 + section / 2,
          ) {
            Cube(x = xYDiameterOuter, y = xYDiameterOuter, z = thickness, center = true)
          }
        }
      }
    }

    // Cable dent
    color(Color.Blue) {
      translate(x = xYDiameterInner / 2 + thickness / 4) {
        Cube(
          x = thickness * 8,
          y = cableDent,
          z = section,
          center = true,
        )
      }
    }
  }
}

fun main() {
  openScad(
    sink = SystemFileSystem.sink(Path(TMP_FOLDER, "pixel-watch-holder.scad")).buffered(),
    fa = .1,
    fs = .1,
  ) {
    PixelWatchHolder()
  }
}
