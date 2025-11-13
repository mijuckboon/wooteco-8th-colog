SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS solution_code;
DROP TABLE IF EXISTS problem;

SET FOREIGN_KEY_CHECKS = 1;

-- ================================================
--  DDL
-- ================================================

CREATE TABLE problem (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL UNIQUE,
    content_file_url VARCHAR(1024),
    source_url VARCHAR(1024),

    -- ENUM 필드 (현재는 문자열, 나중에 FK 전환 가능)
    source VARCHAR(100),
    difficulty VARCHAR(100),
    algorithm_type JSON,
    category JSON,
    class JSON,

    memo_file_url VARCHAR(1024),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,

    CHECK (status IN ('ACTIVE', 'DELETED'))
);


CREATE TABLE solution_code (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    problem_id BIGINT NOT NULL,
    title VARCHAR(255),
    code_file_url VARCHAR(1024) NOT NULL,

    -- ENUM 필드 (현재는 문자열, 나중에 FK 전환 가능)
    language VARCHAR(100),

    memo_file_url VARCHAR(1024),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (problem_id) REFERENCES problem(id) ON DELETE CASCADE,
    CHECK (status IN ('ACTIVE', 'DELETED'))
);
