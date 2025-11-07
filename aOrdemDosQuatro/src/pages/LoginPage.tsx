import React, { useState, useEffect } from 'react';
import { useHistory } from 'react-router-dom';
import { IonContent, IonPage, IonButton, IonInput, IonItem, IonLabel, IonText } from '@ionic/react';
import { isAuthenticated } from '../lib/api';
import { authAPI, setToken } from '../lib/api';
import MainHeader from '../components/MainHeader';

const LoginPage: React.FC = () => {
  const history = useHistory();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  
  useEffect(() => {
      if (isAuthenticated()) {
        history.replace('/dashboard');
        return;
      }
    }, []); 

  const handleSubmit = async (e?: React.FormEvent) => {
    e?.preventDefault();
    setError(null);
    setLoading(true);
    try {
      const res = await authAPI.login({ email, password });
      if (res?.token) {
        setToken(res.token);
        history.replace('/dashboard');
      } else {
        setError('Resposta inválida do servidor');
      }
    } catch (err: any) {
      setError(err?.response?.data?.message || err?.message || 'Erro ao autenticar');
    } finally {
      setLoading(false);
    }
  };

  return (
    <IonPage>
      <MainHeader />

      <IonContent className="ion-padding" style={{ '--background': 'var(--bg-gradient)' }}>
        <form onSubmit={handleSubmit} style={{ maxWidth: 420, margin: '56px auto', color: 'var(--text-primary)' }}>
          <div style={{ marginBottom: 16 }}>
            <IonItem>
              <IonLabel position="stacked" className="label-s">Email</IonLabel>
              <IonInput type="email" value={email} placeholder="seu.email@exemplo.com" onIonChange={e => setEmail(e.detail.value || '')} required />
            </IonItem>
          </div>

          <div style={{ marginBottom: 16 }}>
            <IonItem>
              <IonLabel position="stacked" className="label-s">Senha</IonLabel>
              <IonInput type="password" value={password} placeholder="Sua senha" onIonChange={e => setPassword(e.detail.value || '')} required />
            </IonItem>
          </div>

          {error && (
            <div style={{ marginBottom: 12 }}>
              <IonText color="danger">{error}</IonText>
            </div>
          )}

          <div style={{ display: 'flex', gap: 12, justifyContent: 'center', marginTop: 8 }}>

            <IonButton
                type="submit"
                fill="clear"
                disabled={loading}
                routerLink="/login"
                className="button-m bg-brand-ouro-500 text-inverse py-3 px-8 rounded-md shadow-md hover-bg-brand-ouro-600"
                style={{ border: 'none' }}
            >
              {loading ? 'Entrando...' : 'Entrar'}
            </IonButton>
            <IonButton
                fill="clear"
                routerLink="/create-account"
                className="button-m text-primary rounded-md"
                style={{ background: 'transparent', border: '1px solid var(--border-default)' }}
            >
            Criar Conta
            </IonButton> 
          </div>
        </form>
      </IonContent>
    </IonPage>
  );
};

export default LoginPage;