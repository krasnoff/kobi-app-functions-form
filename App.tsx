import React, { useEffect, useState } from 'react';
import { View, Text, TextInput, StyleSheet, AppState, Button } from 'react-native';
import { requireNativeModule } from 'expo-modules-core';
type Form = { username: string; email: string; message: string };
const bridge = requireNativeModule('FormBridge');
export default function App() {
  const [form, setForm] = useState<Form>({ username: '', email: '', message: '' });
  const [status, setStatus] = useState('');
  
  useEffect(() => {
    const refresh = () => setForm(bridge.getForm());
    const sub = bridge.addListener('onFormChanged', refresh);
    const app = AppState.addEventListener('change', s => {
      if (s === 'active') refresh();
    });

    refresh();

    return () => {
      sub.remove();
      app.remove();
    };
  }, []);
  
  return (
    <View style={s.root}>
      <Text style={s.title}>Contact Form</Text>
      {(['username', 'email', 'message'] as const).map(key => (
        <View key={key}>
          <Text style={s.label}>{key}</Text>
          <TextInput
            style={[
              s.input,
              key === 'message' && { height: 130, textAlignVertical: 'top' },
            ]}
            value={form[key]}
            onChangeText={value => {
              setForm(prev => ({ ...prev, [key]: value }));
              bridge.setField(key, value);
            }}
            multiline={key === 'message'}
            keyboardType={key === 'email' ? 'email-address' : 'default'}
            autoCapitalize={key === 'email' ? 'none' : 'sentences'}
          />
        </View>
      ))}
      <Button title="Save" onPress={() => setStatus('Saved locally')} />
      <Text>{status}</Text>
    </View>
  );
}
const s = StyleSheet.create({
  root: {
    flex: 1,
    padding: 24,
    paddingTop: 70,
    backgroundColor: 'white',
    gap: 16,
  },
  title: {
    fontSize: 28,
    fontWeight: 'bold',
  },
  label: {
    fontSize: 16,
    marginBottom: 8,
    textTransform: 'capitalize',
  },
  input: {
    borderWidth: 1,
    borderColor: '#aaa',
    borderRadius: 8,
    padding: 12,
    color: '#111',
  },
});
