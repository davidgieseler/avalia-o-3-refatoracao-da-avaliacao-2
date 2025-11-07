import React from 'react';

// 1. Importe as imagens
import logoFull from '../assets/images/O4NBG.png';
import logoIcon from '../assets/images/O4NBG1.png';

type OrdemLogoProps = {
  className?: string;
  /**
   * Variante do logo
   * - "full": usa O4NBG.png (símbolo + escrita)
   * - "icon": usa O4NBG1.png (apenas símbolo)
   */
  variant?: 'full' | 'icon';
  /** Largura desejada em pixels. Altura é ajustada automaticamente mantendo proporção */
  width?: number;
  /** Alt text acessível */
  alt?: string;
  /** Priorizar carregamento em páginas acima da dobra */
  priority?: boolean;
};

const OrdemLogo = ({
  className = '',
  variant = 'full',
  width = 240,
  alt = 'A ORDEM DOS QUATRO',
  priority = false,
}: OrdemLogoProps) => {

  // 2. Use as variáveis importadas
  const src = variant === 'icon' ? logoIcon : logoFull;

  // ... (resto da lógica permanece igual)
  const aspectRatio = variant === 'icon' ? 1 : 3 / 2;
  const height = Math.round(width / aspectRatio);
  const loadingStrategy = priority ? 'eager' : 'lazy';

  return (
    <div className={`inline-flex items-center justify-center ${className}`}>
      <img
        src={src}
        alt={alt}
        width={width}
        height={height}
        loading={loadingStrategy}
      />
    </div>
  );
};

export default OrdemLogo;