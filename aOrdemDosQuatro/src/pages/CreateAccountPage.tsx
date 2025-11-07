import React, { useState, useEffect } from 'react';
import { useHistory } from 'react-router-dom';
import { IonContent, IonHeader, IonPage, IonTitle, IonToolbar, IonButton, IonInput, IonItem, IonLabel, IonText } from '@ionic/react';
import { authAPI, isAuthenticated } from '../lib/api';
import axios from 'axios';
import MainHeader from '../components/MainHeader';

const CreateAccountPage: React.FC = () => {
  const history = useHistory();
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [confirmPassword, setConfirmPassword] = useState('');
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

    if (!name.trim() || !email.trim() || !password) {
      setError('Preencha todos os campos.');
      return;
    }

    if (password !== confirmPassword) {
      setError('As senhas não coincidem.');
      return;
    }

    setLoading(true);
    try {
      await authAPI.register({ name: name.trim(), email: email.trim(), password });
      // Ao criar com sucesso, voltar para a página de login
      history.replace('/login');
    } catch (err: any) {
      console.error('Erro ao criar conta:', err);
      if (axios.isAxiosError(err)) {
        setError(err.response?.data?.message || 'Erro ao criar conta. Tente novamente.');
      } else {
        setError('Erro inesperado ao criar conta.');
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <IonPage>
      <MainHeader />

      <IonContent className="ion-padding" style={{ '--background': 'var(--bg-gradient)' }}>
        <form onSubmit={handleSubmit} style={{ maxWidth: 480, margin: '48px auto', color: 'var(--text-primary)' }}>
          <div style={{ marginBottom: 12 }}>
            <IonItem>
              <IonLabel position="stacked" className="label-s" >Nome</IonLabel>
              <IonInput value={name} placeholder="Seu nome completo" onIonChange={e => setName(e.detail.value || '')} required />
            </IonItem>
          </div>

          <div style={{ marginBottom: 12 }}>
            <IonItem>
              <IonLabel position="stacked" className="label-s">Email</IonLabel>
              <IonInput type="email" value={email} placeholder="seu.email@exemplo.com" onIonChange={e => setEmail(e.detail.value || '')} required />
            </IonItem>
          </div>

          <div style={{ marginBottom: 12 }}>
            <IonItem>
              <IonLabel position="stacked" className="label-s">Senha</IonLabel>
              <IonInput type="password" value={password} placeholder="Mínimo 8 caracteres" onIonChange={e => setPassword(e.detail.value || '')} required />
            </IonItem>
          </div>

          <div style={{ marginBottom: 12 }}>
            <IonItem>
              <IonLabel position="stacked" className="label-s">Confirmar Senha</IonLabel>
              <IonInput type="password" value={confirmPassword} placeholder="Digite a senha novamente" onIonChange={e => setConfirmPassword(e.detail.value || '')} required />
            </IonItem>
          </div>

          {error && (
            <div style={{ marginBottom: 12 }}>
              <IonText color="danger">{error}</IonText>
            </div>
          )}

          <div style={{ display: 'flex', gap: 12, justifyContent: 'center', marginTop: 8 }}>
            <IonButton type="submit" disabled={loading} style={{ '--background': 'var(--brand-ouro-500)', '--color': 'var(--text-inverse)', padding: '12px 24px' }}>
              {loading ? 'Criando...' : 'Criar'}
            </IonButton>
          </div>

          <div style={{ marginTop: 18, textAlign: 'center' }}>
            <p className="body-s text-secondary">Já tem uma conta? <a onClick={(e) => { e.preventDefault(); history.push('/login'); }} style={{ color: 'var(--brand-ouro-500)', cursor: 'pointer' }}>Faça Login</a></p>
          </div>
        </form>
      </IonContent>
    </IonPage>
  );
};

export default CreateAccountPage;
