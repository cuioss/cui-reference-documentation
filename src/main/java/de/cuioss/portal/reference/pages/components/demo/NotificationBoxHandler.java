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

import de.cuioss.jsf.api.components.events.ModelPayloadEvent;
import de.cuioss.tools.logging.CuiLogger;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

@Named
@SessionScoped
@EqualsAndHashCode
@ToString
public class NotificationBoxHandler implements Serializable {

    private static final CuiLogger LOGGER = new CuiLogger(NotificationBoxHandler.class);

    @Serial
    private static final long serialVersionUID = 4046443512030148754L;

    private final SortedSet<ZonedDateTime> dismissCalls = new TreeSet<>();

    public void dismissedListener(final ModelPayloadEvent dismissEvent) {
        LOGGER.debug("Dismiss called '%s'", dismissEvent);
        dismissCalls.add(ZonedDateTime.now(ZoneId.systemDefault()));
        if (dismissCalls.size() > 5) {
            dismissCalls.remove(dismissCalls.getFirst());
        }
    }

    public List<ZonedDateTime> getDismissCalls() {
        return new ArrayList<>(dismissCalls);
    }

}
