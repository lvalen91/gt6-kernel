/* Mod_System_RxNotifyHandle @ 0xffffff8008bbc2e0/*Mod_System_RxNotifyHandle*/ body ffffff8008bbc2e0-ffffff8008bbc32b */

void Mod_System_RxNotifyHandle(int param_1)

{
  if (param_1 == 3) {
    g_b1CscTodo = 1;
  }
  else {
    if (param_1 == 2) {
      uRamffffff800a2df79d = 0;
      return;
    }
    if (param_1 == 1) {
      uRamffffff800a2df79d = 1;
      return;
    }
  }
  return;
}


