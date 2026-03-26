Events for user
UserCreatedEvent
UserUpdatedEvent
UserDeletedEvent

Events for Property
PropertyCreatedEvent
PropertyUpdatedEvent
PropertyDeletedEvent 

Senario for USER-SERVICE publish message to topic

Given a user with with status OWNER
Then user must be saved and message should be published to topic
```js
{
	"event": "UserUpdatedEvent",
    "userId": 12345,
    "date": "11-11-1975",
    "contacts":{
        "email": "user@gmail.com",
        "telefone": "944889722"
    }
}
```