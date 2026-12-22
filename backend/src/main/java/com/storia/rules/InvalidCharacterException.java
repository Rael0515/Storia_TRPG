package com.storia.rules;

// 규칙에 안 맞는 캐릭터 입력
public class InvalidCharacterException extends RuntimeException {

    public enum Reason {
        INVALID_ABILITY_SCORES,
        INVALID_SKILL_COUNT,
        DUPLICATE_SKILL,
        SKILL_NOT_IN_CLASS_LIST,
        SKILL_ALREADY_GRANTED
    }

    private final Reason reason;

    public InvalidCharacterException(Reason reason) {
        super(reason.name());
        this.reason = reason;
    }

    public Reason reason() {
        return reason;
    }
}
