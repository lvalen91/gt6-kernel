/* GetIniKeyString @ 0xffffff80088b5a08/*GetIniKeyString*/ body ffffff80088b5a08-ffffff80088b5b8b */

undefined * GetIniKeyString(undefined8 param_1,undefined8 param_2,char *param_3)

{
  char cVar1;
  bool bVar2;
  int iVar3;
  ulong uVar4;
  long lVar5;
  long lVar6;
  ulong uVar7;
  int iVar8;
  ulong uVar9;
  
  uVar4 = strlen(param_3);
  if (0 < (int)uVar4) {
    iVar8 = 0;
    bVar2 = false;
    uVar9 = 0;
    do {
      cVar1 = *param_3;
      if (cVar1 == '\0') {
        return (undefined *)0xffffff8009ad6769/*""*/;
      }
      if (0xfff < iVar8) {
        return (undefined *)0xffffff8009ad6769/*""*/;
      }
      (&szLine)[iVar8] = cVar1;
      if (cVar1 == '@') {
        (&szLine)[iVar8] = 0;
        lVar5 = strchr(&szLine,0x3d);
        if ((!bVar2) || (lVar5 == 0)) {
          strcpy(&tmpstr,0xffffff800991f099/*"["*/);
          strcat(&tmpstr,param_1);
          strcat(&tmpstr,0xffffff8009ada6a9/*"]"*/);
          uVar7 = strlen(&tmpstr);
          iVar3 = strncmp(&tmpstr,&szLine,uVar7);
          iVar8 = 0;
          if (iVar3 == 0) {
            bVar2 = true;
          }
        }
        else {
          lVar6 = strstr(&szLine,param_2);
          if (((lVar6 != 0) && (szLine != '#')) &&
             ((szLine != '/' || (cRamffffff800a2b5ca9 != '/')))) {
            strcpy(&tmpstr,lVar5 + 1);
            return &tmpstr;
          }
          iVar8 = 0;
          bVar2 = true;
        }
      }
      else {
        iVar8 = iVar8 + 1;
      }
      uVar9 = uVar9 + 1;
      param_3 = param_3 + 1;
    } while (uVar9 != (uVar4 & 0xffffffff));
  }
  return (undefined *)0xffffff8009ad6769/*""*/;
}


