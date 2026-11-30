#
# Copyright (c) 2021, RTE (http://www.rte-france.com)
# See AUTHORS.txt
# All rights reserved.
# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, you can obtain one at http://mozilla.org/MPL/2.0/.
# SPDX-License-Identifier: MPL-2.0
#

Test des lois de bilan par région (ECHANG et ECHANGP), sur un réseau à deux régions : AT (bilan initial 305.9 MW) et FR (sans groupe, bilan initial -262.4 MW)
Variante 0 : ECHANG, bilan de FR fixé à -300 MW en ajustant les consommations de FR
Variante 1 : ECHANGP, bilan de AT fixé à 200 MW en baissant les groupes de AT par coût à la baisse croissant (HYDROSWELL_EN.0 puis HYDROANUAL_SILZ)
Les coûts COUBHR sont distincts car, à coût égal, l'ordre des groupes dépend de l'implémentation de std::sort
