将此文件夹放到Ext根目录下即可直接查看本地部分，如需查看远程部分，请配置好web环境通过url访问comboTree.html

menu.json json格式数据，模拟从后台返回的json数据
PinyinFilter.js：提供进行拼音过滤所需要的函数
TreeFilter.js：自定义的类，提供树结点的过滤功能（依赖于PinyinFilter.js）
JsonTreeLoader.js：自定义的TreeLoader，将符合格式json数据转变为树结点
TreeCombo.js：树形下拉框组件（依赖于TreeFilter.js）
comboTreeTest.js：comboTree.html运行用的JS文件