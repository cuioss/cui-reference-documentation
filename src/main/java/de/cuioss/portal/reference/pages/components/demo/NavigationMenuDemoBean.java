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

import de.cuioss.jsf.api.application.navigation.NavigationUtils;
import de.cuioss.jsf.api.components.model.menu.NavigationMenuItem;
import de.cuioss.jsf.api.components.model.menu.NavigationMenuItemContainerImpl;
import de.cuioss.jsf.api.components.model.menu.NavigationMenuItemSingleImpl;
import de.cuioss.portal.ui.api.menu.PortalMenuItem;
import de.cuioss.portal.ui.api.menu.items.AccountMenuItem;
import de.cuioss.portal.ui.api.menu.items.LogoutMenuItem;
import de.cuioss.portal.ui.api.menu.items.UserMenuItem;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static de.cuioss.tools.collect.CollectionLiterals.immutableList;

/**
 * Portal demo navigation menu with nested submenu.
 *
 * @author Sven Haag
 */
@Named
@SessionScoped
@EqualsAndHashCode
@ToString
// The proxy of CDI needs it
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NavigationMenuDemoBean implements Serializable {

    @Serial
    private static final long serialVersionUID = -4202668219654666745L;

    private static final String MENU_ITEM_ID = "demoMenuId";

    private static final String MENU_ITEM_ICON = "cui-icon-star";

    private static final String MENU_ITEM_LABEL = "Demo Menu Item";

    @Getter
    private final List<NavigationMenuItem> navItems = new ArrayList<>();

    private AccountMenuItem accountMenu;

    private UserMenuItem userMenu;

    private LogoutMenuItem logout;

    @Inject
    public NavigationMenuDemoBean(@PortalMenuItem AccountMenuItem accountMenu,
        @PortalMenuItem UserMenuItem userMenu,
        @PortalMenuItem LogoutMenuItem logout) {
        this.accountMenu = accountMenu;
        this.userMenu = userMenu;
        this.logout = logout;
    }

    /**
     * Initialize the {@link NavigationMenuItem}s
     */
    @PostConstruct
    public void init() {
        navItems.add(getNavDemoItem());
    }

    /**
     * @return NavigationMenuItem
     */
    public NavigationMenuItem getNavDemoItem() {
        final var container = new NavigationMenuItemContainerImpl(25);
        container.setTitleValue(MENU_ITEM_LABEL);
        container.setLabelValue(MENU_ITEM_LABEL);
        container.setId(MENU_ITEM_ID);
        container.setIconStyleClass(MENU_ITEM_ICON);
        container.setActiveForAdditionalViewId(
            immutableList(NavigationUtils.getCurrentView(FacesContext.getCurrentInstance()).getViewId()));

        List<NavigationMenuItem> subMenus = new ArrayList<>();

        subMenus.add(accountMenu);

        subMenus.add(userMenu);

        final var child1 = new NavigationMenuItemContainerImpl(1);
        child1.setId("child1");
        child1.setLabelValue("child1labelValue");

        final var child2 = new NavigationMenuItemContainerImpl(2);
        child2.setId("child2");
        child2.setDisabled(true);
        child2.setLabelValue("child2labelValue");

        final var child3 = new NavigationMenuItemContainerImpl(3);
        child3.setId("child3");
        child3.setLabelValue("child3labelValue");

        final var child4 = new NavigationMenuItemSingleImpl(4);
        child4.setId("child4");
        child4.setLabelValue("child4labelValue");
        child4.getOutcomeParameter().put("param1", "value1");

        userMenu.getChildren().add(child1);
        child1.getChildren().add(child2);
        child2.getChildren().add(child3);
        child3.getChildren().add(child4);

        subMenus.add(logout);

        container.setChildren(subMenus);

        return container;
    }
}
