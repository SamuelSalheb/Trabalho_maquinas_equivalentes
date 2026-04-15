section .text
    global _start

_start:
    mov eax, 0      ; a = 0
    mov ebx, 1      ; b = 1
    mov ecx, 5      ; n = 5 (Entrada de exemplo alterada)
    cmp ecx, 1
    jle _fim_base   ; Se n <= 1, pula para fim_base

    mov edx, 2      ; i = 2

_loop:              ; Início do bloco monolítico
    cmp edx, ecx
    jg _fim         ; Se i > n, quebra o laço (goto _fim)

    mov esi, eax    ; t = a
    add esi, ebx    ; t = t + b
    mov eax, ebx    ; a = b
    mov ebx, esi    ; b = t

    inc edx         ; i = i + 1
    jmp _loop       ; Volta incondicionalmente pro início do laço

_fim_base:
    mov ebx, ecx    ; Se n<=1, o resultado é n

_fim:
    mov eax, 1      ; sys_exit
    int 0x80