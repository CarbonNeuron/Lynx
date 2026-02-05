package io.github.carbonneuron.lynx.utilities;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.jetbrains.annotations.NotNull;

public class MessageUtils {
	private MessageUtils() {
	}

	public static Component surround(@NotNull Component component, char firstChar, char secondChar, TextColor color) {
		final Component first = Component.text(firstChar, color);
		final Component second = Component.text(secondChar, color);
		return first.append(component).append(second);
	}

	public static Component surroundWithBrackets(@NotNull Component component, TextColor color) {
		return surround(component, '[', ']', color);
	}

	public static Component serverMessage(@NotNull Component message) {
		return surroundWithBrackets(Component.text("Server", NamedTextColor.LIGHT_PURPLE), NamedTextColor.DARK_GRAY)
				.appendSpace()
				.append(message.colorIfAbsent(NamedTextColor.WHITE));
	}
}
