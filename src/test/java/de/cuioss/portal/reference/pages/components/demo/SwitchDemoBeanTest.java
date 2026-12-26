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
import jakarta.faces.component.behavior.AjaxBehavior;
import jakarta.faces.component.html.HtmlOutputText;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Inject;
import lombok.Getter;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@EnablePortalUiEnvironment
@AddBeanClasses(MessageProducerBean.class)
class SwitchDemoBeanTest extends AbstractPageBeanTest<SwitchDemoBean> {

    @Inject
    @Getter
    SwitchDemoBean underTest;

    @Test
    void shouldNameTheSourceOfTheAjaxEvent() {
        var source = new HtmlOutputText();
        source.setId("switchAjaxListener");
        underTest.setSwitchFAjaxListener(true);

        underTest.ajaxValueChangeListener(new AjaxBehaviorEvent(source, new AjaxBehavior()));

        var messages = FacesContext.getCurrentInstance().getMessageList();
        assertEquals(1, messages.size());
        assertTrue(messages.getFirst().getSummary().contains("switchAjaxListener"), messages.getFirst().getSummary());
        assertTrue(messages.getFirst().getSummary().contains("true"), messages.getFirst().getSummary());
    }
}
