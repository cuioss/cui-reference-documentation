/*
 * Copyright © 2023-present CUI-OpenSource-Software (info@cuioss.de)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.cuioss.portal.reference.pages.portal.bundle;

import de.cuioss.portal.reference.portal.application.ReferenceBundle;
import de.cuioss.portal.ui.test.junit5.EnablePortalUiEnvironment;
import de.cuioss.portal.ui.test.tests.AbstractPageBeanTest;
import jakarta.inject.Inject;
import lombok.Getter;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

@EnablePortalUiEnvironment
@AddBeanClasses(ReferenceBundle.class)
class ResourceBundleOverviewTest extends AbstractPageBeanTest<ResourceBundleOverview> {

    @Inject
    @Getter
    ResourceBundleOverview underTest;

    @Test
    void shouldProvideTheBundles() {
        assertFalse(underTest.getDescriptors().isEmpty());
    }
}
