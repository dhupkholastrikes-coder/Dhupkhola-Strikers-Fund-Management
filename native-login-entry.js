import { registerPlugin, Capacitor } from '@capacitor/core';

window.GoogleCredential = registerPlugin('GoogleCredential');
window.NativeCapacitor = Capacitor;
