import json,sys
N=json.load(open(sys.argv[1]))
fab=[n for n in N if 'qcom,fab-dev' in n or 'qcom,vert-dev' in n]
nd=[n for n in N if 'qcom,bus-dev' in n]
print('fabrics',len(fab),[n['label'][0] for n in fab])
print('nodes',len(nd),'masters',sum(n['_name'].startswith('mas-') for n in nd),'slaves',sum(n['_name'].startswith('slv-') for n in nd))
print('mas-rpm-id present',sum('qcom,mas-rpm-id' in n for n in nd),'slv-rpm-id',sum('qcom,slv-rpm-id' in n for n in nd))
print('ap-owned',sum('qcom,ap-owned' in n for n in nd),'qport',sum('qcom,qport' in n for n in nd),'qos-mode',sum('qcom,qos-mode' in n for n in nd))
print('qport&qosmode same set', {n['_name'] for n in nd if 'qcom,qport' in n}=={n['_name'] for n in nd if 'qcom,qos-mode' in n})
print('other', len(N)-len(fab)-len(nd))
