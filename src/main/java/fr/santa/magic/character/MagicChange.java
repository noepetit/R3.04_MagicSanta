package fr.santa.magic.character;

/**
 * Conveys information when a character’s magic changes
 * @param source Character who has magic change
 * @param delta the variation of magic (+ or -)
 */
public record MagicChange(Character source, int delta) {
}
