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

import de.cuioss.jsf.api.application.message.MessageProducerBean;
import de.cuioss.portal.ui.test.junit5.EnablePortalUiEnvironment;
import de.cuioss.portal.ui.test.tests.AbstractPageBeanTest;
import jakarta.faces.component.html.HtmlOutputText;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import lombok.Getter;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.junit.jupiter.api.Test;
import org.primefaces.event.FlowEvent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@EnablePortalUiEnvironment
@AddBeanClasses(MessageProducerBean.class)
class WizardDemoBeanTest extends AbstractPageBeanTest<WizardDemoBean> {

    @Inject
    @Getter
    WizardDemoBean underTest;

    @Test
    void shouldSkipToConfirmationOnce() {
        var event = new FlowEvent(new HtmlOutputText(), "personal", "address");
        assertEquals("address", underTest.onFlowProcess(event));

        underTest.setSkip(true);
        assertEquals("confirm", underTest.onFlowProcess(event));
        assertFalse(underTest.isSkip());
    }

    @Test
    void shouldReportSaving() {
        underTest.save();
        assertEquals(1, FacesContext.getCurrentInstance().getMessageList().size());
    }
}
