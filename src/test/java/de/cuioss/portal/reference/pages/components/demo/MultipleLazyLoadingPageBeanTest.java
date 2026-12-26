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
package de.cuioss.portal.reference.pages.components.demo;

import de.cuioss.portal.ui.test.junit5.EnablePortalUiEnvironment;
import de.cuioss.portal.ui.test.mocks.PortalLazyLoadingThreadModelMock;
import de.cuioss.portal.ui.test.mocks.PortalLazyLoadingViewControllerMock;
import de.cuioss.portal.ui.test.tests.AbstractPageBeanTest;
import jakarta.inject.Inject;
import lombok.Getter;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@EnablePortalUiEnvironment
@AddBeanClasses({PortalLazyLoadingViewControllerMock.class, PortalLazyLoadingThreadModelMock.class})
class MultipleLazyLoadingPageBeanTest extends AbstractPageBeanTest<MultipleLazyLoadingPageBean> {

    @Inject
    @Getter
    MultipleLazyLoadingPageBean underTest;

    @Inject
    PortalLazyLoadingViewControllerMock viewController;

    @Test
    void shouldLoadContent() {
        // An interrupted thread does not wait for the simulated backend
        Thread.currentThread().interrupt();
        var result = underTest.backendRequest();
        assertTrue(Thread.interrupted());

        assertEquals(List.of("A", "B", "C"), result.getResult());
        underTest.handleResult(result.getResult());
        assertEquals(List.of("A", "B", "C"), underTest.getContent());
    }

    @Test
    void shouldStartTheRequest() {
        underTest.initViewAction();
        assertEquals(1, viewController.getStarted().size());
    }
}
