package mir.app.headless.t3

import mir.app.headless.t3.registry.T3ComponentRegistry
import mir.app.headless.t3.registry.T3ContentComposable
import mir.app.headless.t3.ui.components.T3CeBullets
import mir.app.headless.t3.ui.components.T3CeDefault
import mir.app.headless.t3.ui.components.T3CeHeader
import mir.app.headless.t3.ui.components.T3CeHtml
import mir.app.headless.t3.ui.components.T3CeImage
import mir.app.headless.t3.ui.components.T3CeMenuAbstract
import mir.app.headless.t3.ui.components.T3CeMenuPages
import mir.app.headless.t3.ui.components.T3CeMenuSection
import mir.app.headless.t3.ui.components.T3CeShortcut
import mir.app.headless.t3.ui.components.T3CeTable
import mir.app.headless.t3.ui.components.T3CeText
import mir.app.headless.t3.ui.components.T3CeTextmedia
import mir.app.headless.t3.ui.components.T3CeTextpic
import mir.app.headless.t3.ui.components.T3CeUploads

object T3Defaults {
    fun register() {
        T3ComponentRegistry.addComponent("text") { element, onNavigate ->
            T3CeText(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("textpic") { element, onNavigate ->
            T3CeTextpic(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("textmedia") { element, onNavigate ->
            T3CeTextmedia(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("image") { element, onNavigate ->
            T3CeImage(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("header") { element, onNavigate ->
            T3CeHeader(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("html") { element, onNavigate ->
            T3CeHtml(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("bullets") { element, onNavigate ->
            T3CeBullets(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("table") { element, onNavigate ->
            T3CeTable(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("uploads") { element, onNavigate ->
            T3CeUploads(element, onNavigate)
        }
        T3ComponentRegistry.addComponent("shortcut") { element, onNavigate ->
            T3CeShortcut(element, onNavigate)
        }

        registerMenuType("menu_pages") { element, onNavigate ->
            T3CeMenuPages(element, onNavigate)
        }
        registerMenuType("menu_abstract") { element, onNavigate ->
            T3CeMenuAbstract(element, onNavigate)
        }
        registerMenuType("menu_subpages") { element, onNavigate ->
            T3CeMenuPages(element, onNavigate)
        }
        registerMenuType("menu_sitemap") { element, onNavigate ->
            T3CeMenuPages(element, onNavigate)
        }
        registerMenuType("menu_sitemap_pages") { element, onNavigate ->
            T3CeMenuPages(element, onNavigate)
        }
        registerMenuType("menu_categorized_content") { element, onNavigate ->
            T3CeMenuPages(element, onNavigate)
        }
        registerMenuType("menu_categorized_pages") { element, onNavigate ->
            T3CeMenuPages(element, onNavigate)
        }
        registerMenuType("menu_section") { element, onNavigate ->
            T3CeMenuSection(element, onNavigate)
        }
        registerMenuType("menu_section_pages") { element, onNavigate ->
            T3CeMenuSection(element, onNavigate)
        }

        T3ComponentRegistry.addComponent("default") { element, onNavigate ->
            T3CeDefault(element, onNavigate)
        }
    }

    private fun registerMenuType(
        type: String,
        component: T3ContentComposable,
    ) {
        T3ComponentRegistry.addComponent(type, component)
    }
}
