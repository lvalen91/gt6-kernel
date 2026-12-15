// ==== FUNC __on_dlclose @ 00102000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00105000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00102010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC GetCameraConfigInterface @ 00102020 (fileoff-ish base 00100000)

undefined ** GetCameraConfigInterface(void)

{
  return &PTR_CameraConfigInit_001062e0;
}


// ==== FUNC CameraConfigInit @ 00102030 (fileoff-ish base 00100000)

/* WARNING: Removing unreachable block (ram,0x00102ac8) */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void CameraConfigInit(void)

{
  long lVar1;
  long lVar2;
  long lVar3;
  undefined *puVar4;
  undefined *puVar5;
  bool bVar6;
  int iVar7;
  undefined4 uVar8;
  uint uVar9;
  long lVar10;
  long lVar11;
  undefined8 uVar12;
  ulong uVar13;
  ulong uVar14;
  undefined8 uVar15;
  ulong uVar16;
  long lVar17;
  char *pcVar18;
  undefined8 uVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  code *pcVar22;
  char *pcVar23;
  long lVar24;
  uint uVar25;
  long lVar26;
  long lVar27;
  byte bVar28;
  byte bVar29;
  byte bVar30;
  byte bVar31;
  undefined8 local_d0;
  undefined8 uStack_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined4 uStack_88;
  undefined4 local_84;
  undefined4 uStack_80;
  undefined8 uStack_7c;
  long local_70;
  
  lVar3 = tpidr_el0;
  local_70 = *(long *)(lVar3 + 0x28);
  uStack_7c = 0;
  uStack_80 = 0;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_88 = 0;
  local_84 = 0;
  uStack_90 = 0;
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  uStack_b0 = 0;
  uStack_c8 = 0;
  local_d0 = 0;
  property_get("sys.xs9922.config",&local_d0,&DAT_00100eef);
  lVar10 = __strlen_chk(&local_d0,0x5c);
  puVar4 = PTR_AIS_LOG_LVL_STR_00105238;
  pcVar23 = "/vendor/etc/camera/ais_camera_config.xml";
  if (lVar10 != 0) {
    pcVar23 = "/vendor/etc/camera/camera_config_qcm6125_xs9922b_pr2000.xml";
    if ((short)local_d0 != 0x31) {
      pcVar23 = "/vendor/etc/camera/ais_camera_config.xml";
    }
  }
  ais_log(0,3,"%s:%d %s CameraConfig xml file name:%s\n","CameraConfigXMLParseFile",0x2ee,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00105238 + 0x18),pcVar23);
  iVar7 = access(pcVar23,0);
  if (iVar7 == 0) {
    lVar10 = xmlParseFile(pcVar23);
    if (lVar10 == 0) {
      ais_log(0,3,"%s:%d %s CameraConfig file not parsed successfully\n","CameraConfigXMLParseFile",
              0x2fa,*(undefined8 *)(puVar4 + 0x18));
    }
    else {
      lVar11 = xmlDocGetRootElement(lVar10);
      if (lVar11 == 0) {
        uVar19 = *(undefined8 *)(puVar4 + 0x18);
        pcVar23 = "%s:%d %s Empty CameraConfig file\n";
        uVar12 = 0x304;
      }
      else {
        iVar7 = xmlStrcmp(*(undefined8 *)(lVar11 + 0x10),"CameraConfig");
        if (iVar7 == 0) {
          pcVar23 = (char *)xmlGetProp(lVar11,"version");
          if (pcVar23 == (char *)0x0) {
            ais_log(0,3,"%s:%d %s could not get attribute version\n","CameraConfigXMLParseFile",
                    0x316,*(undefined8 *)(puVar4 + 0x18));
            uVar13 = 0;
          }
          else {
            uVar13 = strtoul(pcVar23,(char **)0x0,0);
            puVar5 = PTR_xmlFree_00105240;
            (**(code **)PTR_xmlFree_00105240)(pcVar23);
            uVar19 = _UNK_001008c8;
            uVar12 = _DAT_001008c0;
            if ((int)uVar13 == 0x301) {
              lVar11 = *(long *)(lVar11 + 0x18);
              if (lVar11 == 0) {
                iVar7 = 0;
                bVar6 = false;
              }
              else {
                do {
                  iVar7 = xmlStrcmp(*(undefined8 *)(lVar11 + 0x10),"board");
                  if (iVar7 == 0) {
                    lVar27 = xmlGetProp(lVar11,&DAT_00100dc6);
                    if (lVar27 == 0) {
                      ais_log(0,7,"%s:%d %s optional attribute name not defined\n",
                              "CameraConfigXMLParseFile",0x329,*(undefined8 *)(puVar4 + 0x38));
                    }
                    else {
                      snprintf(&DAT_00107044,0x40,(char *)0x40);
                      (**(code **)puVar5)(lVar27);
                    }
                    pcVar23 = (char *)xmlGetProp(lVar11,&DAT_00101329);
                    if (pcVar23 == (char *)0x0) {
                      ais_log(0,7,"%s:%d %s optional attribute dump not defined\n",
                              "CameraConfigXMLParseFile",0x32a,*(undefined8 *)(puVar4 + 0x38));
                    }
                    else {
                      uVar13 = strtoul(pcVar23,(char **)0x0,0);
                      DAT_001070ec = (int)uVar13;
                      (**(code **)puVar5)(pcVar23);
                    }
                    pcVar23 = (char *)xmlGetProp(lVar11,"boardType");
                    if (pcVar23 == (char *)0x0) {
                      uVar25 = 0;
                    }
                    else {
                      iVar7 = strncmp(pcVar23,"CAMERA_HW_BOARD_QCM6125",0x17);
                      uVar25 = (uint)(iVar7 == 0);
                      (**(code **)puVar5)(pcVar23);
                    }
                    lVar27 = *(long *)(lVar11 + 0x18);
                    DAT_00107040 = uVar25;
                    if (lVar27 == 0) goto LAB_00103a54;
                    do {
                      iVar7 = xmlStrcmp(*(undefined8 *)(lVar27 + 0x10),"i2cDevs");
                      if (iVar7 == 0) {
                        lVar24 = *(long *)(lVar27 + 0x18);
                        if (lVar24 == 0) {
                          iVar7 = 0;
                        }
                        else {
                          uVar25 = 0;
                          do {
                            iVar7 = xmlStrcmp(*(undefined8 *)(lVar24 + 0x10),"i2cDev");
                            if (iVar7 == 0) {
                              if (1 < uVar25) {
                                uVar19 = *(undefined8 *)(puVar4 + 0x18);
                                pcVar23 = "%s:%d %s Number of i2cDev exceeds max %d\n";
                                pcVar18 = "CameraConfigXMLParseI2CDevs";
                                uVar12 = 400;
                                uVar15 = 2;
                                goto LAB_00103bdc;
                              }
                              lVar26 = xmlGetProp(lVar24,&DAT_00100dc6);
                              if (lVar26 == 0) {
                                ais_log(0,7,"%s:%d %s optional attribute name not defined\n",
                                        "CameraConfigXMLParseI2CDevs",0x195,
                                        *(undefined8 *)(puVar4 + 0x38));
                                lVar26 = *(long *)(lVar24 + 0x18);
                              }
                              else {
                                snprintf(&DAT_001070b0 + (ulong)uVar25 * 0x2c,0xffffffffffffffff,
                                         (char *)0x10);
                                (**(code **)puVar5)(lVar26);
                                lVar26 = *(long *)(lVar24 + 0x18);
                              }
                              if (lVar26 != 0) {
                                uVar13 = (ulong)uVar25;
                                do {
                                  iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"properties");
                                  if (iVar7 == 0) {
                                    pcVar23 = (char *)xmlGetProp(lVar26,"i2ctype");
                                    if (pcVar23 == (char *)0x0) {
                                      iVar7 = 0;
                                    }
                                    else {
                                      iVar7 = strncmp(pcVar23,"CAMERA_I2C_TYPE_CCI",0x13);
                                      if (iVar7 == 0) {
                                        iVar7 = 1;
                                      }
                                      else {
                                        iVar7 = strncmp(pcVar23,"CAMERA_I2C_TYPE_I2C",0x13);
                                        iVar7 = (uint)(iVar7 == 0) << 1;
                                      }
                                      (**(code **)puVar5)(pcVar23);
                                    }
                                    (&DAT_00107094)[uVar13 * 0xb] = iVar7;
                                    pcVar23 = (char *)xmlGetProp(lVar26,"device_id");
                                    if (pcVar23 == (char *)0x0) {
                                      ais_log(0,7,
                                              "%s:%d %s optional attribute device_id not defined\n",
                                              "CameraConfigXMLParseI2CDevs",0x19e,
                                              *(undefined8 *)(puVar4 + 0x38));
                                    }
                                    else {
                                      uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                      pcVar22 = *(code **)puVar5;
                                      (&DAT_00107098)[uVar13 * 0xb] = (int)uVar14;
                                      (*pcVar22)(pcVar23);
                                    }
                                    pcVar23 = (char *)xmlGetProp(lVar26,"port_id");
                                    if (pcVar23 == (char *)0x0) {
                                      ais_log(0,7,
                                              "%s:%d %s optional attribute port_id not defined\n",
                                              "CameraConfigXMLParseI2CDevs",0x19f,
                                              *(undefined8 *)(puVar4 + 0x38));
                                    }
                                    else {
                                      uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                      pcVar22 = *(code **)puVar5;
                                      (&DAT_0010709c)[uVar13 * 0xb] = (int)uVar14;
                                      (*pcVar22)(pcVar23);
                                    }
                                  }
                                  else {
                                    iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"sda_pin");
                                    if (iVar7 == 0) {
                                      pcVar23 = (char *)xmlGetProp(lVar26,&DAT_00100a91);
                                      if (pcVar23 == (char *)0x0) {
                                        ais_log(0,7,"%s:%d %s optional attribute gpio not defined\n"
                                                ,"CameraConfigXMLParseI2CDevs",0x1a5,
                                                *(undefined8 *)(puVar4 + 0x38));
                                      }
                                      else {
                                        uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                        pcVar22 = *(code **)puVar5;
                                        (&DAT_001070a0)[uVar13 * 0xb] = (int)uVar14;
                                        (*pcVar22)(pcVar23);
                                      }
                                      pcVar23 = (char *)xmlGetProp(lVar26,"function");
                                      if (pcVar23 == (char *)0x0) {
                                        ais_log(0,7,
                                                "%s:%d %s optional attribute function not defined\n"
                                                ,"CameraConfigXMLParseI2CDevs",0x1a6,
                                                *(undefined8 *)(puVar4 + 0x38));
                                        (&DAT_001070a4)[uVar13 * 0xb] = 0;
                                      }
                                      else {
                                        strtoul(pcVar23,(char **)0x0,0);
                                        (**(code **)puVar5)(pcVar23);
                                        (&DAT_001070a4)[uVar13 * 0xb] = 0;
                                      }
                                    }
                                    else {
                                      iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"scl_pin");
                                      if (iVar7 == 0) {
                                        pcVar23 = (char *)xmlGetProp(lVar26,&DAT_00100a91);
                                        if (pcVar23 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute gpio not defined\n",
                                                  "CameraConfigXMLParseI2CDevs",0x1ad,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          (&DAT_001070a8)[uVar13 * 0xb] = (int)uVar14;
                                          (*pcVar22)(pcVar23);
                                        }
                                        pcVar23 = (char *)xmlGetProp(lVar26,"function");
                                        if (pcVar23 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute function not defined\n"
                                                  ,"CameraConfigXMLParseI2CDevs",0x1ae,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          strtoul(pcVar23,(char **)0x0,0);
                                          (**(code **)puVar5)(pcVar23);
                                        }
                                        (&DAT_001070ac)[uVar13 * 0xb] = 0;
                                      }
                                    }
                                  }
                                  lVar26 = *(long *)(lVar26 + 0x30);
                                } while (lVar26 != 0);
                              }
                              uVar25 = uVar25 + 1;
                            }
                            else {
                              uVar15 = xmlNodeIsText(lVar24);
                              if ((int)uVar15 == 0) {
                                ais_log(uVar15,3,"%s:%d %s CameraConfig %s inside %s\n",
                                        "CameraConfigXMLParseI2CDevs",0x1b8,
                                        *(undefined8 *)(puVar4 + 0x18),
                                        *(undefined8 *)(lVar24 + 0x10),
                                        *(undefined8 *)(lVar27 + 0x10));
                                goto LAB_00103be0;
                              }
                            }
                            lVar24 = *(long *)(lVar24 + 0x30);
                          } while (lVar24 != 0);
                          iVar7 = 0;
                        }
                      }
                      else {
                        iVar7 = xmlStrcmp(*(undefined8 *)(lVar27 + 0x10),"inputDevs");
                        if ((iVar7 == 0) && (lVar24 = *(long *)(lVar27 + 0x18), lVar24 != 0)) {
                          uVar25 = 0;
                          do {
                            iVar7 = xmlStrcmp(*(undefined8 *)(lVar24 + 0x10),"inputDev");
                            if (iVar7 == 0) {
                              if (5 < uVar25) {
                                uVar19 = *(undefined8 *)(puVar4 + 0x18);
                                pcVar23 = "%s:%d %s Number of inputDev exceeds max %d\n";
                                pcVar18 = "CameraConfigXMLParseInputDevs";
                                uVar12 = 0x21d;
                                uVar15 = 6;
LAB_00103bdc:
                                ais_log(0,3,pcVar23,pcVar18,uVar12,uVar19,uVar15);
LAB_00103be0:
                                bVar6 = true;
                                iVar7 = -1;
                                goto LAB_001021d4;
                              }
                              lVar26 = *(long *)(lVar24 + 0x18);
                              pcVar23 = (char *)xmlGetProp(lVar24,"devId");
                              if (pcVar23 == (char *)0x0) {
                                ais_log(0,7,"%s:%d %s optional attribute devId not defined\n",
                                        "CameraConfigXMLParseInputDevs",0x224,
                                        *(undefined8 *)(puVar4 + 0x38));
                                uVar9 = 0;
                              }
                              else {
                                uVar13 = strtoul(pcVar23,(char **)0x0,0);
                                uVar9 = (uint)uVar13;
                                (**(code **)puVar5)(pcVar23);
                              }
                              uVar13 = (ulong)uVar25;
                              lVar2 = uVar13 * 0x234;
                              *(uint *)(&DAT_00106308 + lVar2) = uVar9 | 0xa15001d0;
                              if (lVar26 == 0) {
                                iVar7 = 0;
                              }
                              else {
                                uVar9 = 0;
                                do {
                                  pcVar23 = "CameraConfigParseInputDevProperties";
                                  iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"properties");
                                  if (iVar7 == 0) {
                                    lVar17 = *(long *)(lVar26 + 0x18);
                                    if (lVar17 == 0) {
                                      ais_log(0,3,
                                              "%s:%d %s Missing input device properties config\n",
                                              "CameraConfigParseInputDevProperties",0x1c9,
                                              *(undefined8 *)(puVar4 + 0x18));
LAB_001039cc:
                                      iVar7 = -1;
                                      goto LAB_00102a84;
                                    }
                                    do {
                                      iVar7 = xmlStrcmp(*(undefined8 *)(lVar17 + 0x10),"config");
                                      if (iVar7 == 0) {
                                        pcVar18 = (char *)xmlGetProp(lVar17,"subdevId");
                                        if (pcVar18 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute subdevId not defined\n"
                                                  ,"CameraConfigParseInputDevProperties",0x1d1,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar18,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          *(int *)(&DAT_00106314 + lVar2) = (int)uVar14;
                                          (*pcVar22)(pcVar18);
                                        }
                                        pcVar18 = (char *)xmlGetProp(lVar17,&DAT_00101533);
                                        if (pcVar18 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute type not defined\n",
                                                  "CameraConfigParseInputDevProperties",0x1d2,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar18,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          *(int *)(&DAT_00106318 + lVar2) = (int)uVar14;
                                          (*pcVar22)(pcVar18);
                                        }
                                        pcVar18 = (char *)xmlGetProp(lVar17,"numSensors");
                                        if (pcVar18 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute numSensors not defined\n"
                                                  ,"CameraConfigParseInputDevProperties",0x1d3,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar18,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          *(int *)(&DAT_0010631c + lVar2) = (int)uVar14;
                                          (*pcVar22)(pcVar18);
                                        }
                                        pcVar18 = (char *)xmlGetProp(lVar17,"powersaveMode");
                                        if (pcVar18 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute powersaveMode not defined\n"
                                                  ,"CameraConfigParseInputDevProperties",0x1d4,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar18,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          *(int *)(&DAT_00106330 + lVar2) = (int)uVar14;
                                          (*pcVar22)(pcVar18);
                                        }
                                        *(undefined4 *)(&DAT_0010630c + lVar2) =
                                             *(undefined4 *)(&DAT_00106314 + lVar2);
                                      }
                                      else {
                                        iVar7 = xmlStrcmp(*(undefined8 *)(lVar17 + 0x10),"dev_gpio")
                                        ;
                                        if (iVar7 == 0) {
                                          pcVar18 = (char *)xmlGetProp(lVar17,&DAT_00101169);
                                          if (pcVar18 == (char *)0x0) {
                                            ais_log(0,7,
                                                  "%s:%d %s optional attribute idx not defined\n",
                                                  "CameraConfigParseInputDevProperties",0x1da,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            uVar14 = 0;
                                          }
                                          else {
                                            uVar14 = strtoul(pcVar18,(char **)0x0,0);
                                            (**(code **)puVar5)(pcVar18);
                                            if (2 < (uint)uVar14) {
                                              uVar20 = *(undefined8 *)(puVar4 + 0x18);
                                              pcVar18 = 
                                              "%s:%d %s De-serializer GPIO idx exceeds max %d\n";
                                              uVar15 = 0x1de;
                                              goto LAB_00103998;
                                            }
                                          }
                                          pcVar18 = (char *)xmlGetProp(lVar17,"config");
                                          if (pcVar18 != (char *)0x0) {
                                            uVar16 = strtoul(pcVar18,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 4 +
                                                    0x106324) = (int)uVar16;
                                            goto LAB_001031a0;
                                          }
                                          uVar20 = *(undefined8 *)(puVar4 + 0x38);
                                          pcVar18 = 
                                          "%s:%d %s optional attribute config not defined\n";
                                          uVar15 = 0x1e3;
LAB_001031c4:
                                          ais_log(0,7,pcVar18,"CameraConfigParseInputDevProperties",
                                                  uVar15,uVar20);
                                        }
                                        else {
                                          iVar7 = xmlStrcmp(*(undefined8 *)(lVar17 + 0x10),"sensor")
                                          ;
                                          if (iVar7 == 0) {
                                            pcVar18 = (char *)xmlGetProp(lVar17,&DAT_00100e03);
                                            if (pcVar18 == (char *)0x0) {
                                              ais_log(0,3,"%s:%d %s could not get attribute link\n",
                                                      "CameraConfigParseInputDevProperties",0x1e9,
                                                      *(undefined8 *)(puVar4 + 0x18));
                                              uVar14 = 0;
                                            }
                                            else {
                                              uVar14 = strtoul(pcVar18,(char **)0x0,0);
                                              (**(code **)puVar5)(pcVar18);
                                              if (3 < (uint)uVar14) {
                                                uVar20 = *(undefined8 *)(puVar4 + 0x18);
                                                pcVar18 = "%s:%d %s Link exceeds max %d\n";
                                                uVar15 = 0x1ed;
                                                uVar21 = 4;
                                                goto LAB_001039c8;
                                              }
                                            }
                                            pcVar18 = (char *)xmlGetProp(lVar17,&DAT_00101533);
                                            if (pcVar18 == (char *)0x0) {
                                              ais_log(0,7,
                                                  "%s:%d %s optional attribute type not defined\n",
                                                  "CameraConfigParseInputDevProperties",0x1f2,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            }
                                            else {
                                              uVar16 = strtoul(pcVar18,(char **)0x0,0);
                                              pcVar22 = *(code **)puVar5;
                                              *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 0x14
                                                      + 0x106334) = (int)uVar16;
                                              (*pcVar22)(pcVar18);
                                            }
                                            pcVar18 = (char *)xmlGetProp(lVar17,"serAlias");
                                            if (pcVar18 == (char *)0x0) {
                                              ais_log(0,7,
                                                  "%s:%d %s optional attribute serAlias not defined\n"
                                                  ,"CameraConfigParseInputDevProperties",499,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            }
                                            else {
                                              uVar16 = strtoul(pcVar18,(char **)0x0,0);
                                              pcVar22 = *(code **)puVar5;
                                              *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 0x14
                                                      + 0x106338) = (int)uVar16;
                                              (*pcVar22)(pcVar18);
                                            }
                                            pcVar18 = (char *)xmlGetProp(lVar17,"snsrAlias");
                                            if (pcVar18 == (char *)0x0) {
                                              ais_log(0,7,
                                                  "%s:%d %s optional attribute snsrAlias not defined\n"
                                                  ,"CameraConfigParseInputDevProperties",500,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            }
                                            else {
                                              uVar16 = strtoul(pcVar18,(char **)0x0,0);
                                              pcVar22 = *(code **)puVar5;
                                              *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 0x14
                                                      + 0x10633c) = (int)uVar16;
                                              (*pcVar22)(pcVar18);
                                            }
                                            pcVar18 = (char *)xmlGetProp(lVar17,"snsrModeId");
                                            if (pcVar18 == (char *)0x0) {
                                              ais_log(0,7,
                                                  "%s:%d %s optional attribute snsrModeId not defined\n"
                                                  ,"CameraConfigParseInputDevProperties",0x1f5,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            }
                                            else {
                                              uVar16 = strtoul(pcVar18,(char **)0x0,0);
                                              pcVar22 = *(code **)puVar5;
                                              *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 0x14
                                                      + 0x106340) = (int)uVar16;
                                              (*pcVar22)(pcVar18);
                                            }
                                            pcVar18 = (char *)xmlGetProp(lVar17,"fsyncMode");
                                            if (pcVar18 == (char *)0x0) {
                                              uVar20 = *(undefined8 *)(puVar4 + 0x38);
                                              pcVar18 = 
                                              "%s:%d %s optional attribute fsyncMode not defined\n";
                                              uVar15 = 0x1f6;
                                              goto LAB_001031c4;
                                            }
                                            uVar16 = strtoul(pcVar18,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 0x14 +
                                                    0x106344) = (int)uVar16;
LAB_001031a0:
                                            (*pcVar22)(pcVar18);
                                          }
                                        }
                                      }
                                      lVar17 = *(long *)(lVar17 + 0x30);
                                    } while (lVar17 != 0);
                                  }
                                  else {
                                    iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"driverInfo");
                                    if (iVar7 == 0) {
                                      pcVar23 = (char *)xmlGetProp(lVar26,"devCategory");
                                      if (pcVar23 == (char *)0x0) {
                                        iVar7 = 0;
                                      }
                                      else {
                                        iVar7 = strncmp(pcVar23,"CAMERA_DEVICE_CATEGORY_SENSOR",0x1d
                                                       );
                                        iVar7 = (uint)(iVar7 == 0) << 1;
                                        (**(code **)puVar5)(pcVar23);
                                      }
                                      *(int *)(&DAT_00106384 + lVar2) = iVar7;
                                      lVar17 = xmlGetProp(lVar26,"libName");
                                      if (lVar17 == 0) {
                                        ais_log(0,7,
                                                "%s:%d %s optional attribute libName not defined\n",
                                                "CameraConfigXMLParseInputDevs",0x230,
                                                *(undefined8 *)(puVar4 + 0x38));
                                      }
                                      else {
                                        snprintf((char *)(lVar2 + 0x106388),0x40,(char *)0x40);
                                        (**(code **)puVar5)(lVar17);
                                      }
                                      lVar17 = xmlGetProp(lVar26,"openFcn");
                                      if (lVar17 == 0) {
                                        ais_log(0,7,
                                                "%s:%d %s optional attribute openFcn not defined\n",
                                                "CameraConfigXMLParseInputDevs",0x231,
                                                *(undefined8 *)(puVar4 + 0x38));
                                      }
                                      else {
                                        snprintf((char *)(lVar2 + 0x1063c8),0x40,(char *)0x40);
                                        (**(code **)puVar5)(lVar17);
                                      }
                                      *(uint *)(&DAT_00106408 + lVar2) =
                                           *(uint *)(&DAT_00106308 + lVar2);
                                    }
                                    else {
                                      iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"i2cPort");
                                      if (iVar7 == 0) {
                                        pcVar23 = (char *)xmlGetProp(lVar26,"i2ctype");
                                        if (pcVar23 == (char *)0x0) {
                                          iVar7 = 0;
                                        }
                                        else {
                                          iVar7 = strncmp(pcVar23,"CAMERA_I2C_TYPE_CCI",0x13);
                                          if (iVar7 == 0) {
                                            iVar7 = 1;
                                          }
                                          else {
                                            iVar7 = strncmp(pcVar23,"CAMERA_I2C_TYPE_I2C",0x13);
                                            iVar7 = (uint)(iVar7 == 0) << 1;
                                          }
                                          (**(code **)puVar5)(pcVar23);
                                        }
                                        *(int *)(&DAT_0010650c + lVar2) = iVar7;
                                        pcVar23 = (char *)xmlGetProp(lVar26,"device_id");
                                        if (pcVar23 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute device_id not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x239,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          *(int *)(&DAT_00106510 + lVar2) = (int)uVar14;
                                          (*pcVar22)(pcVar23);
                                        }
                                        pcVar23 = (char *)xmlGetProp(lVar26,"port_id");
                                        if (pcVar23 == (char *)0x0) {
                                          ais_log(0,7,
                                                  "%s:%d %s optional attribute port_id not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x23a,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                        }
                                        else {
                                          uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                          pcVar22 = *(code **)puVar5;
                                          *(int *)(&DAT_00106514 + lVar2) = (int)uVar14;
                                          (*pcVar22)(pcVar23);
                                        }
                                        iVar7 = *(int *)(&DAT_00106514 + lVar2);
                                        lVar17 = 1;
                                        if (DAT_001070c8 != iVar7) {
                                          lVar17 = 2;
                                        }
                                        lVar1 = 0;
                                        if (DAT_0010709c != iVar7) {
                                          lVar1 = lVar17;
                                        }
                                        *(undefined4 *)(&DAT_0010651c + lVar2) =
                                             (&DAT_001070a0)[lVar1 * 0xb];
                                        *(undefined4 *)(&DAT_00106520 + lVar2) =
                                             (&DAT_001070a4)[lVar1 * 0xb];
                                        *(undefined4 *)(&DAT_00106524 + lVar2) =
                                             (&DAT_001070a8)[lVar1 * 0xb];
                                        *(undefined4 *)(&DAT_00106528 + lVar2) =
                                             (&DAT_001070ac)[lVar1 * 0xb];
                                        *(undefined4 *)(&DAT_0010650c + lVar2) =
                                             (&DAT_00107094)[lVar1 * 0xb];
                                        uVar15 = *(undefined8 *)(&DAT_001070b0 + lVar1 * 0x2c);
                                        *(undefined8 *)(lVar2 + 0x106534) =
                                             *(undefined8 *)(lVar1 * 0x2c + 0x1070b8);
                                        *(undefined8 *)(&DAT_0010652c + lVar2) = uVar15;
                                      }
                                      else {
                                        iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),"csiInfo");
                                        if (iVar7 == 0) {
                                          pcVar23 = (char *)xmlGetProp(lVar26,"csiId");
                                          if (pcVar23 == (char *)0x0) {
                                            ais_log(0,7,
                                                  "%s:%d %s optional attribute csiId not defined\n",
                                                  "CameraConfigXMLParseInputDevs",0x245,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                          }
                                          else {
                                            uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            (&DAT_0010640c)[lVar2] = (char)uVar14;
                                            (*pcVar22)(pcVar23);
                                          }
                                          pcVar23 = (char *)xmlGetProp(lVar26,"numLanes");
                                          if (pcVar23 == (char *)0x0) {
                                            ais_log(0,7,
                                                  "%s:%d %s optional attribute numLanes not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x246,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                          }
                                          else {
                                            uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            (&DAT_0010640d)[lVar2] = (char)uVar14;
                                            (*pcVar22)(pcVar23);
                                          }
                                          pcVar23 = (char *)xmlGetProp(lVar26,"laneAssign");
                                          if (pcVar23 == (char *)0x0) {
                                            ais_log(0,7,
                                                  "%s:%d %s optional attribute laneAssign not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x247,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                          }
                                          else {
                                            uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            *(short *)(&DAT_0010640e + lVar2) = (short)uVar14;
                                            (*pcVar22)(pcVar23);
                                          }
                                          pcVar23 = (char *)xmlGetProp(lVar26,"numIfeMap");
                                          if (pcVar23 == (char *)0x0) {
                                            ais_log(0,7,
                                                  "%s:%d %s optional attribute numIfeMap not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x248,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                          }
                                          else {
                                            uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            (&DAT_00106414)[lVar2] = (char)uVar14;
                                            (*pcVar22)(pcVar23);
                                          }
                                          pcVar23 = (char *)xmlGetProp(lVar26,"ifeMap");
                                          if (pcVar23 == (char *)0x0) {
                                            ais_log(0,7,
                                                  "%s:%d %s optional attribute ifeMap not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x249,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                          }
                                          else {
                                            uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                            pcVar22 = *(code **)puVar5;
                                            *(int *)(&DAT_00106410 + lVar2) = (int)uVar14;
                                            (*pcVar22)(pcVar23);
                                          }
                                          (&DAT_00106310)[lVar2] = (&DAT_0010640c)[lVar2];
                                        }
                                        else {
                                          iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),
                                                            &DAT_00100a91);
                                          if (iVar7 == 0) {
                                            uVar14 = CameraConfigXMLParseGpioSignalType(lVar26);
                                            pcVar23 = (char *)xmlGetProp(lVar26,&DAT_0010132e);
                                            if (pcVar23 == (char *)0x0) {
                                              ais_log(0,7,
                                                  "%s:%d %s optional attribute num not defined\n",
                                                  "CameraConfigXMLParseInputDevs",0x259,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            }
                                            else {
                                              uVar16 = strtoul(pcVar23,(char **)0x0,0);
                                              pcVar22 = *(code **)puVar5;
                                              *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 8 +
                                                      0x10642c) = (int)uVar16;
                                              (*pcVar22)(pcVar23);
                                            }
                                            pcVar23 = (char *)xmlGetProp(lVar26,"config");
                                            if (pcVar23 == (char *)0x0) {
                                              ais_log(0,7,
                                                  "%s:%d %s optional attribute config not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x25a,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                            }
                                            else {
                                              uVar16 = strtoul(pcVar23,(char **)0x0,0);
                                              pcVar22 = *(code **)puVar5;
                                              *(int *)(uVar13 * 0x234 + (uVar14 & 0xffffffff) * 8 +
                                                      0x106430) = (int)uVar16;
                                              (*pcVar22)(pcVar23);
                                            }
                                          }
                                          else {
                                            iVar7 = xmlStrcmp(*(undefined8 *)(lVar26 + 0x10),
                                                              &DAT_00101136);
                                            if (iVar7 == 0) {
                                              if (2 < uVar9) {
                                                uVar20 = *(undefined8 *)(puVar4 + 0x18);
                                                pcVar18 = 
                                                "%s:%d %s Number of interrupts exceeds max %d\n";
                                                pcVar23 = "CameraConfigXMLParseInputDevs";
                                                uVar15 = 0x262;
LAB_00103998:
                                                uVar21 = 3;
LAB_001039c8:
                                                ais_log(0,3,pcVar18,pcVar23,uVar15,uVar20,uVar21);
                                                goto LAB_001039cc;
                                              }
                                              uVar8 = CameraConfigXMLParseGpioSignalType(lVar26);
                                              uVar14 = (ulong)uVar9;
                                              *(undefined4 *)
                                               (uVar13 * 0x234 + uVar14 * 0x20 + 0x1064ac) = uVar8;
                                              pcVar23 = (char *)xmlGetProp(lVar26,"pin_id");
                                              if (pcVar23 == (char *)0x0) {
                                                ais_log(0,7,
                                                  "%s:%d %s optional attribute pin_id not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x269,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                              }
                                              else {
                                                uVar16 = strtoul(pcVar23,(char **)0x0,0);
                                                pcVar22 = *(code **)puVar5;
                                                *(int *)(uVar13 * 0x234 + uVar14 * 0x20 + 0x1064b4)
                                                     = (int)uVar16;
                                                (*pcVar22)(pcVar23);
                                              }
                                              pcVar23 = (char *)xmlGetProp(lVar26,"intr_type");
                                              if (pcVar23 == (char *)0x0) {
                                                uVar8 = 0;
                                              }
                                              else {
                                                iVar7 = strncmp(pcVar23,"CAMERA_GPIO_INTR_TLMM",0x15
                                                               );
                                                if (iVar7 == 0) {
                                                  uVar8 = 2;
                                                }
                                                else {
                                                  iVar7 = strncmp(pcVar23,"CAMERA_GPIO_INTR_PMIC",
                                                                  0x15);
                                                  uVar8 = 3;
                                                  if (iVar7 != 0) {
                                                    uVar8 = 0;
                                                  }
                                                }
                                                (**(code **)puVar5)(pcVar23);
                                              }
                                              *(undefined4 *)
                                               (uVar13 * 0x234 + uVar14 * 0x20 + 0x1064b0) = uVar8;
                                              pcVar23 = (char *)xmlGetProp(lVar26,"trigger");
                                              if (pcVar23 == (char *)0x0) {
                                                uVar8 = 0;
                                              }
                                              else {
                                                iVar7 = strncmp(pcVar23,"CAMERA_GPIO_TRIGGER_RISING"
                                                                ,0x1a);
                                                if (iVar7 == 0) {
                                                  uVar8 = 1;
                                                }
                                                else {
                                                  iVar7 = strncmp(pcVar23,
                                                  "CAMERA_GPIO_TRIGGER_FALLING",0x1b);
                                                  if (iVar7 == 0) {
                                                    uVar8 = 2;
                                                  }
                                                  else {
                                                    iVar7 = strncmp(pcVar23,
                                                  "CAMERA_GPIO_TRIGGER_EDGE",0x18);
                                                  if (iVar7 == 0) {
                                                    uVar8 = 3;
                                                  }
                                                  else {
                                                    iVar7 = strncmp(pcVar23,
                                                  "CAMERA_GPIO_TRIGGER_LEVEL_LOW",0x1d);
                                                  if (iVar7 == 0) {
                                                    uVar8 = 4;
                                                  }
                                                  else {
                                                    iVar7 = strncmp(pcVar23,
                                                  "CAMERA_GPIO_TRIGGER_LEVEL_HIGH",0x1e);
                                                  uVar8 = 5;
                                                  if (iVar7 != 0) {
                                                    uVar8 = 0;
                                                  }
                                                  }
                                                  }
                                                  }
                                                }
                                                (**(code **)puVar5)(pcVar23);
                                              }
                                              *(undefined4 *)
                                               (uVar13 * 0x234 + uVar14 * 0x20 + 0x1064b8) = uVar8;
                                              pcVar23 = (char *)xmlGetProp(lVar26,"gpio_cfg");
                                              if (pcVar23 == (char *)0x0) {
                                                ais_log(0,7,
                                                  "%s:%d %s optional attribute gpio_cfg not defined\n"
                                                  ,"CameraConfigXMLParseInputDevs",0x26d,
                                                  *(undefined8 *)(puVar4 + 0x38));
                                                uVar8 = 0;
                                              }
                                              else {
                                                uVar16 = strtoul(pcVar23,(char **)0x0,0);
                                                uVar8 = (undefined4)uVar16;
                                                (**(code **)puVar5)(pcVar23);
                                              }
                                              lVar17 = uVar14 * 0x20 + uVar13 * 0x234;
                                              bVar28 = (byte)uVar8;
                                              bVar29 = (byte)((uint)uVar8 >> 8);
                                              bVar30 = (byte)((uint)uVar8 >> 0x10);
                                              bVar31 = (byte)((uint)uVar8 >> 0x18);
                                              uVar9 = uVar9 + 1;
                                              *(ulong *)(&DAT_00106308 + lVar17 + 0x1bc) =
                                                   CONCAT17(bVar31 & (byte)((ulong)uVar19 >> 0x38),
                                                            CONCAT16(bVar30 & (byte)((ulong)uVar19
                                                                                    >> 0x30),
                                                                     CONCAT15(bVar29 & (byte)((ulong
                                                  )uVar19 >> 0x28),
                                                  CONCAT14(bVar28 & (byte)((ulong)uVar19 >> 0x20),
                                                           CONCAT13(bVar31 & (byte)((ulong)uVar19 >>
                                                                                   0x18),
                                                                    CONCAT12(bVar30 & (byte)((ulong)
                                                  uVar19 >> 0x10),
                                                  CONCAT11(bVar29 & (byte)((ulong)uVar19 >> 8),
                                                           bVar28 & (byte)uVar19)))))));
                                              *(ulong *)(&DAT_00106308 + lVar17 + 0x1b4) =
                                                   CONCAT17(bVar31 & (byte)((ulong)uVar12 >> 0x38),
                                                            CONCAT16(bVar30 & (byte)((ulong)uVar12
                                                                                    >> 0x30),
                                                                     CONCAT15(bVar29 & (byte)((ulong
                                                  )uVar12 >> 0x28),
                                                  CONCAT14(bVar28 & (byte)((ulong)uVar12 >> 0x20),
                                                           CONCAT13(bVar31 & (byte)((ulong)uVar12 >>
                                                                                   0x18),
                                                                    CONCAT12(bVar30 & (byte)((ulong)
                                                  uVar12 >> 0x10),
                                                  CONCAT11(bVar29 & (byte)((ulong)uVar12 >> 8),
                                                           bVar28 & (byte)uVar12)))))));
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                  lVar26 = *(long *)(lVar26 + 0x30);
                                } while (lVar26 != 0);
                                iVar7 = 0;
                              }
LAB_00102a84:
                              uVar25 = uVar25 + 1;
                              if (iVar7 != 0) break;
                            }
                            else {
                              uVar15 = xmlNodeIsText(lVar24);
                              if ((int)uVar15 == 0) {
                                ais_log(uVar15,3,"%s:%d %s CameraConfig %s inside %s\n",
                                        "CameraConfigXMLParseInputDevs",0x27d,
                                        *(undefined8 *)(puVar4 + 0x18),
                                        *(undefined8 *)(lVar24 + 0x10),
                                        *(undefined8 *)(lVar27 + 0x10));
                                goto LAB_00103be0;
                              }
                              iVar7 = 0;
                            }
                            lVar24 = *(long *)(lVar24 + 0x30);
                          } while (lVar24 != 0);
                        }
                        else {
                          iVar7 = 0;
                        }
                      }
                      if (iVar7 != 0) break;
                      lVar27 = *(long *)(lVar27 + 0x30);
                    } while (lVar27 != 0);
                  }
                  else {
                    iVar7 = xmlStrcmp(*(undefined8 *)(lVar11 + 0x10),"inputMapping");
                    if (iVar7 == 0) {
                      lVar27 = *(long *)(lVar11 + 0x18);
                      if (lVar27 == 0) {
                        uVar25 = 0;
                        iVar7 = 0;
                      }
                      else {
                        uVar25 = 0;
                        do {
                          iVar7 = xmlStrcmp(*(undefined8 *)(lVar27 + 0x10),"inputMap");
                          if (iVar7 == 0) {
                            if (7 < uVar25) {
                              ais_log(0,3,"%s:%d %s Number of mappings exceeds max %d\n",
                                      "CameraConfigXMLParseInputMapping",0x294,
                                      *(undefined8 *)(puVar4 + 0x18),8);
                              iVar7 = -1;
                              break;
                            }
                            lVar24 = *(long *)(lVar27 + 0x18);
                            pcVar23 = (char *)xmlGetProp(lVar27,"qcarcamId");
                            if (pcVar23 == (char *)0x0) {
                              ais_log(0,7,"%s:%d %s optional attribute qcarcamId not defined\n",
                                      "CameraConfigXMLParseInputMapping",0x299,
                                      *(undefined8 *)(puVar4 + 0x38));
                            }
                            else {
                              uVar13 = strtoul(pcVar23,(char **)0x0,0);
                              pcVar22 = *(code **)puVar5;
                              (&DAT_001070f0)[(ulong)uVar25 * 5] = (int)uVar13;
                              (*pcVar22)(pcVar23);
                            }
                            iVar7 = 0;
                            if (lVar24 != 0) {
                              uVar13 = (ulong)uVar25;
                              bVar6 = false;
                              do {
                                iVar7 = xmlStrcmp(*(undefined8 *)(lVar24 + 0x10),"inputSrc");
                                if (iVar7 == 0) {
                                  if (bVar6) {
                                    ais_log(0,3,
                                            "%s:%d %s Number of inputSrc for inputMap[%d] exceeds max %d\n"
                                            ,"CameraConfigXMLParseInputMapping",0x2a3,
                                            *(undefined8 *)(puVar4 + 0x18),uVar25,8);
                                    iVar7 = -1;
                                    break;
                                  }
                                  pcVar23 = (char *)xmlGetProp(lVar24,"devId");
                                  if (pcVar23 == (char *)0x0) {
                                    ais_log(0,7,"%s:%d %s optional attribute devId not defined\n",
                                            "CameraConfigXMLParseInputMapping",0x2a9,
                                            *(undefined8 *)(puVar4 + 0x38));
                                    uVar9 = 0;
                                  }
                                  else {
                                    uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                    uVar9 = (uint)uVar14;
                                    (**(code **)puVar5)(pcVar23);
                                  }
                                  (&DAT_001070fc)[uVar13 * 5] = uVar9 | 0xa15001d0;
                                  pcVar23 = (char *)xmlGetProp(lVar24,"srcId");
                                  if (pcVar23 == (char *)0x0) {
                                    ais_log(0,7,"%s:%d %s optional attribute srcId not defined\n",
                                            "CameraConfigXMLParseInputMapping",0x2ac,
                                            *(undefined8 *)(puVar4 + 0x38));
                                  }
                                  else {
                                    uVar14 = strtoul(pcVar23,(char **)0x0,0);
                                    pcVar22 = *(code **)puVar5;
                                    (&DAT_00107100)[uVar13 * 5] = (int)uVar14;
                                    (*pcVar22)(pcVar23);
                                  }
                                  bVar6 = true;
                                  *(undefined8 *)((long)&DAT_001070f4 + uVar13 * 0x14) =
                                       *(undefined8 *)(&DAT_001070fc + uVar13 * 5);
                                }
                                lVar24 = *(long *)(lVar24 + 0x30);
                                iVar7 = 0;
                              } while (lVar24 != 0);
                            }
                            uVar25 = uVar25 + 1;
                            if (iVar7 != 0) break;
                          }
                          else {
                            iVar7 = 0;
                          }
                          lVar27 = *(long *)(lVar27 + 0x30);
                        } while (lVar27 != 0);
                      }
                      DAT_00107190 = uVar25;
                    }
                    else {
LAB_00103a54:
                      iVar7 = 0;
                    }
                  }
                } while ((iVar7 == 0) && (lVar11 = *(long *)(lVar11 + 0x30), lVar11 != 0));
                bVar6 = iVar7 != 0;
              }
              goto LAB_001021d4;
            }
          }
          ais_log(0,3,"%s:%d %s Unsupported CameraConfig version 0x%x (require 0x%x)\n",
                  "CameraConfigXMLParseFile",0x319,*(undefined8 *)(puVar4 + 0x18),
                  uVar13 & 0xffffffff,0x301);
          xmlFreeDoc(lVar10);
          bVar6 = true;
          iVar7 = -1;
          goto LAB_001021d4;
        }
        uVar19 = *(undefined8 *)(puVar4 + 0x18);
        pcVar23 = "%s:%d %s Wrong CameraConfig file format, root node != CameraConfig\n";
        uVar12 = 0x30e;
      }
      ais_log(0,3,pcVar23,"CameraConfigXMLParseFile",uVar12,uVar19);
      xmlFreeDoc(lVar10);
    }
  }
  else {
    ais_log(0,3,"%s:%d %s CameraConfig file not available. Will use defaults\n",
            "CameraConfigXMLParseFile",0x2f1,*(undefined8 *)(puVar4 + 0x18));
    lVar10 = 0;
  }
  bVar6 = true;
  iVar7 = -1;
LAB_001021d4:
  xmlFreeDoc(lVar10);
  if ((!bVar6) && (DAT_001070ec != 0)) {
    ais_log(0,6,"%s:%d %s CameraConfig Parsed XML board %s\n","CameraConfigDumpBoardInfo",0x2c9,
            *(undefined8 *)(puVar4 + 0x30),&DAT_00107044);
  }
  if (iVar7 == 0) {
    uVar12 = 0;
  }
  else {
    uVar8 = CameraPlatform_GetChipId();
    ais_log(0,3,"%s:%d %s CameraConfig not implemented for chipId=%d\n","CameraConfigInit",0x8f,
            *(undefined8 *)(puVar4 + 0x18),uVar8);
    uVar12 = 0xffffffff;
  }
  if (*(long *)(lVar3 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar12);
  }
  return;
}


// ==== FUNC CameraConfigDeinit @ 00103bf8 (fileoff-ish base 00100000)

undefined8 CameraConfigDeinit(void)

{
  return 0;
}


// ==== FUNC GetCameraBoardInfo @ 00103c04 (fileoff-ish base 00100000)

undefined * GetCameraBoardInfo(void)

{
  return &DAT_00106308;
}


// ==== FUNC GetCameraConfigVersion @ 00103c14 (fileoff-ish base 00100000)

undefined8 GetCameraConfigVersion(void)

{
  return 0x301;
}


// ==== FUNC GetCameraChannelInfo @ 00103c20 (fileoff-ish base 00100000)

undefined8 GetCameraChannelInfo(undefined8 *param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  undefined8 uVar2;
  
  uVar1 = DAT_00107190;
  uVar2 = 0xffffffff;
  if ((param_1 != (undefined8 *)0x0) && (param_2 != (undefined4 *)0x0)) {
    uVar2 = 0;
    *param_1 = &DAT_001070f0;
    *param_2 = uVar1;
  }
  return uVar2;
}


// ==== FUNC snprintf @ 00103c54 (fileoff-ish base 00100000)

/* snprintf(char*, unsigned long pass_object_size1, char const*, ...) */

int snprintf(char *__s,size_t __maxlen,char *__format,...)

{
  long lVar1;
  int iVar2;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar3;
  undefined8 in_d0;
  undefined8 local_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = &local_90;
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  local_88 = in_x5;
  uStack_80 = in_x6;
  local_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = __vsnprintf_chk((int)__s,__format,0,__maxlen,&DAT_00100b54,&local_70,in_x6,in_x7,in_d0);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC CameraConfigXMLParseGpioSignalType @ 00103d08 (fileoff-ish base 00100000)

undefined4 CameraConfigXMLParseGpioSignalType(undefined8 param_1)

{
  int iVar1;
  char *__s1;
  undefined4 uVar2;
  
  __s1 = (char *)xmlGetProp(param_1,&DAT_00100d1e);
  if (__s1 == (char *)0x0) {
    uVar2 = 0xf;
  }
  else {
    iVar1 = strncmp(__s1,"CAMERA_GPIO_INTR",0x10);
    if (iVar1 == 0) {
      uVar2 = 0xc;
    }
    else {
      iVar1 = strncmp(__s1,"CAMERA_GPIO_RESET",0x11);
      if (iVar1 == 0) {
        uVar2 = 0;
      }
      else {
        iVar1 = strncmp(__s1,"CAMERA_GPIO_VANA",0x10);
        if (iVar1 == 0) {
          uVar2 = 4;
        }
        else {
          iVar1 = strncmp(__s1,"CAMERA_GPIO_VDIG",0x10);
          if (iVar1 == 0) {
            uVar2 = 5;
          }
          else {
            iVar1 = strncmp(__s1,"CAMERA_GPIO_VIO",0xf);
            if (iVar1 == 0) {
              uVar2 = 3;
            }
            else {
              iVar1 = strncmp(__s1,"CAMERA_GPIO_VAF",0xf);
              if (iVar1 == 0) {
                uVar2 = 6;
              }
              else {
                iVar1 = strncmp(__s1,"CAMERA_GPIO_STANDBY",0x13);
                if (iVar1 == 0) {
                  uVar2 = 1;
                }
                else {
                  iVar1 = strncmp(__s1,"CAMERA_GPIO_CUSTOM1",0x13);
                  if (iVar1 == 0) {
                    uVar2 = 10;
                  }
                  else {
                    iVar1 = strncmp(__s1,"CAMERA_GPIO_CUSTOM2",0x13);
                    if (iVar1 == 0) {
                      uVar2 = 0xb;
                    }
                    else {
                      iVar1 = strncmp(__s1,"CAMERA_GPIO_PASS_PIN",0x14);
                      if (iVar1 == 0) {
                        uVar2 = 0xd;
                      }
                      else {
                        iVar1 = strncmp(__s1,"CAMERA_GPIO_LOCK_PIN",0x14);
                        uVar2 = 0xe;
                        if (iVar1 != 0) {
                          uVar2 = 0xf;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    (**(code **)PTR_xmlFree_00105240)(__s1);
  }
  return uVar2;
}


// ==== FUNC FUN_00103ec0 @ 00103ec0 (fileoff-ish base 00100000)

void FUN_00103ec0(void)

{
  (*(code *)PTR_00105258)();
  return;
}


