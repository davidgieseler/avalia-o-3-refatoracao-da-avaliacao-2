import { IonHeader, IonToolbar, IonTitle, IonIcon } from '@ionic/react';
import { useHistory } from 'react-router-dom';
import OrdemLogo from './OrdemLogo';

// Este componente é baseado no código que você forneceu.
const MainHeader: React.FC = () => {

  const history = useHistory(); // <-- PASSO 2

  const handleTitleClick = () => {
    // Ajuste a rota se necessário (ex: '/')
    history.push('/home'); 
  };

  return (
    <IonHeader style={{ borderBottom: '1px solid var(--border-default)' }}>
      <IonToolbar className="bg-surface-800 border-b border-default px-6" style={{ '--background': 'var(--surface-900)', '--color': 'var(--text-primary)' }}>
        <div 
          style={{ 
            display: 'flex', 
            alignItems: 'center', 
            cursor: 'pointer',
            width: 'fit-content' // <-- ADICIONE ISSO
          }}
          onClick={handleTitleClick} // Adiciona a ação de clique
        >
          {/* Pequeno placeholder para o ícone/local do logo no header */}
          <OrdemLogo variant="icon" width={32} />
          <IonTitle className="brand-ouro-500 body-m font-bold">A Ordem dos Quatro</IonTitle>
        </div>
      </IonToolbar>
    </IonHeader>
  );
};

export default MainHeader;