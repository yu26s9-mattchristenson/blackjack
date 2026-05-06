# flow chart for app

this is a flow chart....


``` plantuml
@startuml
start

group For each item in set
:Do something with item;
:Maybe more steps;
end group

stop
@enduml
```

``` mermaid
flowchart TD
    A([Start]) --> B

    subgraph G["For each item in set"]
        B[Do something with item]
        C[Maybe more steps]
        B --> C
    end

    C --> D([End])
```
