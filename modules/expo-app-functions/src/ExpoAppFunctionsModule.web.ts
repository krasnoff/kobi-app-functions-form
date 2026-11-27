import { registerWebModule, NativeModule } from 'expo';

import { ExpoAppFunctionsModuleEvents } from './ExpoAppFunctions.types';

// ExpoAppFunctionsModule is not available on the web platform.
class ExpoAppFunctionsModule extends NativeModule<ExpoAppFunctionsModuleEvents> {}

export default registerWebModule(ExpoAppFunctionsModule, 'ExpoAppFunctionsModule');
