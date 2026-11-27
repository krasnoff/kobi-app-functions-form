import { NativeModule, requireNativeModule } from 'expo';

import { ExpoAppFunctionsModuleEvents } from './ExpoAppFunctions.types';

declare class ExpoAppFunctionsModule extends NativeModule<ExpoAppFunctionsModuleEvents> {
  hello(): string;
  setValueAsync(value: string): Promise<void>;
}

export default requireNativeModule<ExpoAppFunctionsModule>('ExpoAppFunctions');
