# Run Ollama and LLMs on Mac/Linux using native app

These commands are useful to start and run ollama on Mac/Linux developer machines using native app.

In first terminal execute the command and leave it running, press `Ctrl+C` to stop ollama engine

    ollama serve

To increase context size, set the environment variable to higher value and start ollama

    export OLLAMA_CONTEXT_LENGTH="32768"

    ollama serve

In second terminal, pull the LLM model

    ollama pull gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf

In second terminal, pull the embedding model 

    ollama pull qwen3-embedding:0.6b

In third terminal, pull the multimodal LLM model 

    ollama pull gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf

In second terminal execute the command and leave it running, type `/bye` to exit and stop the LLM

    ollama run gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf

To run LLM in non-interactive mode and keep it alive for 60 minutes, in the second terminal execute the command

    ollama run gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf "Hi" --keepalive 60m

To run LLM in non-interactive mode and keep it forever, in the second terminal execute the command

    ollama run gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf "Hi" --keepalive -1m

To explicitly stop an LLM running in non-interactive mode

    ollama stop gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf