import { IonContent, IonHeader, IonPage, IonTitle, IonToolbar, IonButton } from '@ionic/react';
import OrdemLogo from '../components/OrdemLogo';
import MainHeader from '../components/MainHeader';

const HomePage: React.FC = () => {
  return (
    <IonPage>
      {/* Header compacto com pequeno bloco de logo à esquerda */}
      <MainHeader />

      <IonContent
        className="ion-padding"
        style={{
          '--background': 'var(--bg-gradient)',
          display: 'flex',
          justifyContent: 'center'
        }}
      >
        <div style={{ width: '100%', maxWidth: 1100, margin: '0 auto', textAlign: 'center', paddingTop: 10, paddingBottom: 80 }}>
          <div>
            <OrdemLogo className="mx-auto" width={260} />
          </div>

          {/* Título principal */}
          <h1 className="display-l text-primary" style={{ letterSpacing: '0.06em', marginBottom: 18 }}>
            BEM-VINDO A ORDEM
          </h1>

          {/* Subtítulo/descritivo */}
          <p className="body-m text-secondary" style={{ maxWidth: 760, margin: '0 auto', marginTop: 6 }}>
            Gerencie campanhas, convide jogadores e mantenha suas fichas organizadas em um só lugar.
          </p>

          {/* Botões: ouro grande e outline escuro */}
          <div className="mt-8" style={{ display: 'flex', justifyContent: 'center', gap: 20 }}>
            <IonButton
                fill="clear"
                routerLink="/login"
                className="button-m bg-brand-ouro-500 text-inverse py-3 px-8 rounded-md shadow-md hover-bg-brand-ouro-600"
                style={{ border: 'none' }}
            >
              ENTRAR / CADASTRAR
            </IonButton>

            <IonButton
                fill="clear"
                routerLink="/dashboard"
                className="button-m text-primary py-3 px-6 rounded-md"
                style={{ background: 'transparent', border: '1px solid var(--border-default)' }}
            >
            DASHBOARD
            </IonButton>            
          </div>
        </div>
      </IonContent>
    </IonPage>
  );
};

export default HomePage;