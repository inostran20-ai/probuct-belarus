import unittest

from interest import extract_features, matches_interest


class InterestTests(unittest.TestCase):
    def test_extracts_keywords_tags_and_durations(self) -> None:
        features = extract_features(["Обзор #Telegram 1:23", "еще 2 мин"])

        self.assertIn("обзор", features.keywords)
        self.assertIn("#telegram", features.tags)
        self.assertEqual(features.durations, [83, 120])

    def test_matches_case_insensitively(self) -> None:
        features = extract_features(["Полезный обзор"])

        self.assertTrue(matches_interest("Новый ОБЗОР видео", features))

    def test_empty_features_do_not_match(self) -> None:
        self.assertFalse(matches_interest("текст", extract_features([])))


if __name__ == "__main__":
    unittest.main()
