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

import de.cuioss.jsf.api.application.message.MessageProducer;
import de.cuioss.uimodel.field.DynamicFieldType;
import de.cuioss.uimodel.field.LabeledDynamicField;
import de.cuioss.uimodel.field.impl.BaseLabeledDynamicField;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ViewScoped
@Named
@EqualsAndHashCode
@ToString
public class InputGuardDemoBean implements Serializable {

    @Serial
    private static final long serialVersionUID = 201827856732556695L;

    private MessageProducer messageProducer;

    @Getter
    @Setter
    private String input1 = "Some Input to be guarded";

    @Getter
    @Setter
    private boolean guard2ButtonRendered = true;

    @Getter
    @Setter
    private Integer input2 = 10;

    @Getter
    @Setter
    private boolean guard2Rendered = true;

    @Getter
    @Setter
    private boolean guarded2State = false;

    @Getter
    private List<LabeledDynamicField<?>> inputList;

    /**
     * CDI proxy constructor. Public, because the property test creates the bean with it.
     */
    public InputGuardDemoBean() {
    }

    @Inject
    public InputGuardDemoBean(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @PostConstruct
    public void initBean() {
        inputList = new ArrayList<>();
        inputList.add(new BaseLabeledDynamicField<>(DynamicFieldType.STRING.createDynamicField("First", true), "first",
            "common.field.name.first", null));
        inputList.add(new BaseLabeledDynamicField<>(DynamicFieldType.STRING.createDynamicField("Second", true),
            "second", "common.field.name", null));
        inputList.add(new BaseLabeledDynamicField<>(DynamicFieldType.STRING.createDynamicField("", true), "other",
            "common.field.other", null));
    }

    public void guard2ValueChangeListener(ValueChangeEvent changeEvent) {
        messageProducer.addGlobalMessage("Detected Change for guard, new value=" + changeEvent.getNewValue(),
            FacesMessage.SEVERITY_INFO);
    }

    public void input2ValueChangeListener(ValueChangeEvent changeEvent) {
        messageProducer.addGlobalMessage("Detected Change for input2, new value=" + changeEvent.getNewValue(),
            FacesMessage.SEVERITY_INFO);
    }

}
