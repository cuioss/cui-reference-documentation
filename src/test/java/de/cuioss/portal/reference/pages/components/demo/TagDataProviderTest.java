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
import de.cuioss.jsf.api.components.events.ModelPayloadEvent;
import de.cuioss.portal.ui.test.junit5.EnablePortalUiEnvironment;
import de.cuioss.portal.ui.test.tests.AbstractPageBeanTest;
import jakarta.faces.component.html.HtmlInputText;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.inject.Inject;
import lombok.Getter;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@EnablePortalUiEnvironment
@AddBeanClasses(MessageProducerBean.class)
class TagDataProviderTest extends AbstractPageBeanTest<TagDataProvider> {

    @Inject
    @Getter
    TagDataProvider underTest;

    @Test
    void shouldRemoveDisposedName() {
        var name = underTest.getFirstNames().getFirst();
        var occurrences = underTest.getFirstNames().stream().filter(name::equals).count();

        underTest.disposeListener(new ModelPayloadEvent(new HtmlInputText(), name));

        assertEquals(occurrences - 1, underTest.getFirstNames().stream().filter(name::equals).count());
        assertEquals(1, FacesContext.getCurrentInstance().getMessageList().size());
    }

    @Test
    void shouldReportTheChangedNames() {
        var types = underTest.getFirstNamesTypes();
        assertFalse(types.isEmpty());

        underTest.valueChange(new ValueChangeEvent(new HtmlInputText(), null, types));

        var summary = FacesContext.getCurrentInstance().getMessageList().getFirst().getSummary();
        types.forEach(type -> assertTrue(summary.contains(type.getIdentifier()), summary));
    }
}
