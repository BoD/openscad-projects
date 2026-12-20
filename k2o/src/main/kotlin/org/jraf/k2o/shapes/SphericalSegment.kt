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

@file:Suppress("SameParameterValue")

package org.jraf.k2o.shapes

import androidx.compose.runtime.Composable
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import org.jraf.k2o.dsl.openScad
import org.jraf.k2o.projects.TMP_FOLDER
import org.jraf.k2o.stdlib.Cube
import org.jraf.k2o.stdlib.Sphere
import org.jraf.k2o.stdlib.intersection
import org.jraf.k2o.stdlib.resize
import org.jraf.k2o.units.Length
import org.jraf.k2o.units.Length.Companion.mm

@Composable
fun SphericalSegment(
  xYDiameter: Length,
  zDiameter: Length,
  section: Length,
) {
  intersection {
    resize(z = zDiameter, auto = false) {
      Sphere(diameter = xYDiameter)
    }
    Cube(x = xYDiameter, y = xYDiameter, z = section, center = true)
  }
}

fun main() {
  openScad(SystemFileSystem.sink(Path(TMP_FOLDER, "spherical-segment.scad")).buffered(), 1.0, 1.0) {
    SphericalSegment(
      xYDiameter = 32.8.mm,
      section = 10.2.mm,
      zDiameter = 25.mm,
    )
  }
}
