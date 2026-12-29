from __future__ import annotations

import re
from dataclasses import dataclass, field
from itertools import chain
from typing import Iterable

_WORD_RE = re.compile(r"\w+", re.UNICODE)
_HASHTAG_RE = re.compile(r"#\w+", re.UNICODE)
_DURATION_RE = re.compile(r"(?<!\d)(\d+):([0-5]\d)(?!\d)")
_MINUTES_RE = re.compile(r"(\d+)\s*(?:мин|минут)", re.IGNORECASE)


@dataclass
class InterestFeatures:
    keywords: set[str] = field(default_factory=set)
    durations: list[int] = field(default_factory=list)
    tags: set[str] = field(default_factory=set)


def extract_features(samples: Iterable[str]) -> InterestFeatures:
    features = InterestFeatures()
    for sample in samples:
        normalized = sample.casefold()
        features.keywords.update(
            word for word in _WORD_RE.findall(normalized) if len(word) > 3
        )
        features.tags.update(tag.casefold() for tag in _HASHTAG_RE.findall(sample))
        features.durations.extend(
            int(minutes) * 60 + int(seconds)
            for minutes, seconds in _DURATION_RE.findall(sample)
        )
        features.durations.extend(
            int(minutes) * 60 for minutes in _MINUTES_RE.findall(sample)
        )
    return features


def matches_interest(text: str, features: InterestFeatures) -> bool:
    if not text:
        return False
    normalized = text.casefold()
    return any(
        term in normalized for term in chain(features.keywords, features.tags)
    )
