CREATE TABLE IF NOT EXISTS chunks (
                                      id        bigserial PRIMARY KEY,
                                      url       text NOT NULL,
                                      content   text NOT NULL,
                                      embedding vector(1536) NOT NULL
    );

CREATE INDEX IF NOT EXISTS chunks_url_idx ON chunks (url);
CREATE INDEX IF NOT EXISTS chunks_embedding_hnsw_idx
    ON chunks USING hnsw (embedding vector_cosine_ops);