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
package de.cuioss.portal.reference.pages;

import de.cuioss.jsf.api.application.message.MessageProducerBean;
import de.cuioss.portal.ui.test.junit5.EnablePortalUiEnvironment;
import de.cuioss.test.jsf.mocks.CuiMockResource;
import de.cuioss.test.jsf.mocks.CuiMockResourceHandler;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@EnablePortalUiEnvironment
@AddBeanClasses(MessageProducerBean.class)
class PrimeFacesIconsOverviewPageBeanTest {

    private static final String CSS = """
        .ui-icon-tag:before {
        .ui-icon-star:before {
        .other:before {
        """;

    @Inject
    PrimeFacesIconsOverviewPageBean underTest;

    @BeforeEach
    void provideStylesheet() {
        var resource = new CuiMockResource();
        resource.setInputStream(new ByteArrayInputStream(CSS.getBytes(StandardCharsets.UTF_8)));
        var handler = new CuiMockResourceHandler();
        handler.getAvailableResouces().put(CuiMockResourceHandler.createResourceMapKey("icons.css",
            "de.cuioss.portal.css"), resource);
        FacesContext.getCurrentInstance().getApplication().setResourceHandler(handler);
    }

    @Test
    void shouldFindTheIconsOfTheStylesheet() {
        assertEquals(List.of("ui-icon-tag", "ui-icon-star"), underTest.getData());
    }
}
